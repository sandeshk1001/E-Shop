package com.example.shop.service.serviceImplementation;

import com.example.shop.Dao.OrderDao;
import com.example.shop.Dto.Admin.OrderList;
import com.example.shop.Dto.Admin.UserDetails;
import com.example.shop.Dto.checkout.CheckoutItemDto;
import com.example.shop.Dto.order.OrderDto;
import com.example.shop.Dto.order.OrderProductDto;
import com.example.shop.Dto.order.ShowOrderDto;
import com.example.shop.comman.ApiResponse;
import com.example.shop.entity.User;
import com.example.shop.entity.order.OrderProductDetail;
import com.example.shop.entity.order.Orders;
import com.example.shop.exception.CustomException;
import com.example.shop.repository.OrderProductDetailRepository;
import com.example.shop.repository.OrdersRepository;
import com.example.shop.service.OrderService;
import com.example.shop.Dto.checkout.StripeResponse;
import com.example.shop.service.ProductService;
import com.example.shop.service.UserService;
import com.stripe.Stripe;
import com.stripe.exception.StripeException;
import com.stripe.model.checkout.Session;
import com.stripe.param.checkout.SessionCreateParams;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.text.SimpleDateFormat;
import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    @Value("${BASE_URL}")
    private String baseUrl;

    @Value("${STRIPE_SERCRET_KEY}")
    private String apiKey;

    @Autowired
    OrderProductDetailRepository orderProductDetailRepository;

    @Autowired
    OrdersRepository orderRepository;

    @Autowired
    AutheticateTokenServiceImpl autheticateToken;

    @Autowired
    ProductService productService;

    @Autowired
    UserService userService;

    @Autowired
    OrderDao orderDao;

    //------------- for stripe intrigation -----------------------------
    @Override
    public ResponseEntity<StripeResponse> stripeResponse(List<CheckoutItemDto> checkoutItemDtoList){
        Session session = createSession(checkoutItemDtoList);
//        System.out.println("URL :"+session.getUrl());
        StripeResponse stripeResponse = new StripeResponse(session.getId(), session.getUrl());

        return new ResponseEntity<>(stripeResponse, HttpStatus.OK);
    }

    public Session createSession(List<CheckoutItemDto> checkoutItemDtoList) {

        String successURL =baseUrl+"payment/success/{CHECKOUT_SESSION_ID}";
        String failedURL =baseUrl+"payment/failed";

        Stripe.apiKey =apiKey;
        List<SessionCreateParams.LineItem> sessionItemList=new ArrayList<>();

        for (CheckoutItemDto checkoutItemDto:checkoutItemDtoList) {
            sessionItemList.add(createSessionLineItem(checkoutItemDto));
        }

        // build the session param
        SessionCreateParams params = SessionCreateParams.builder()
                .addPaymentMethodType(SessionCreateParams.PaymentMethodType.CARD)
                .setMode(SessionCreateParams.Mode.PAYMENT)
                .setCancelUrl(failedURL)
                .addAllLineItem(sessionItemList)
                .setSuccessUrl(successURL)
                .build();
        Session session =null;
        try {
            session=Session.create(params);
        } catch (StripeException e) {
            e.printStackTrace();
            throw new CustomException("Error :"+e.getMessage());
        }
        return session;
    }

    private SessionCreateParams.LineItem createSessionLineItem(CheckoutItemDto checkoutItemDto) {
        return  SessionCreateParams.LineItem.builder()
                .setPriceData(createPriceData(checkoutItemDto))
                .setQuantity((long) checkoutItemDto.getQuantity())
                .build();
    }

    // create total price
    SessionCreateParams.LineItem.PriceData createPriceData(CheckoutItemDto checkoutItemDto) {
        System.out.println("price data :"+(long) checkoutItemDto.getPrice()*100);
        return SessionCreateParams.LineItem.PriceData.builder()
                .setCurrency("INR")
                .setUnitAmount((long) checkoutItemDto.getPrice()*100)
                .setProductData(
                        SessionCreateParams.LineItem.PriceData.ProductData.builder()
                                .setName(checkoutItemDto.getProductName())
                                .build())
                .build();
    }

    public ResponseEntity<ApiResponse> getSessionDetail(String id) throws StripeException {
        Stripe.apiKey =apiKey;
        Session session = Session.retrieve(id);
        return new ResponseEntity<>(new ApiResponse(true,session.getPaymentStatus()),HttpStatus.OK);
    }

    //------------------for save orders ---------------------------------
    @Override
    public ResponseEntity<ApiResponse> saveOrder(OrderDto orderDto, String token) {
        System.out.println(orderDto);
        autheticateToken.authenticate(token);
        User user = autheticateToken.getUser(token);
        Orders orders = new Orders(user,orderDto.getStatus(),orderDto.getTotalAmount());
        List<OrderProductDetail> orderProductDetailsList = new ArrayList<>();
        orderDto.getProducts().forEach(orderProductDto -> orderProductDetailsList.add(new OrderProductDetail(orderProductDto)));
        orderProductDetailsList.forEach(orderProductDetail -> orderProductDetail.setOrders(orders));
        orderProductDetailsList.forEach(orderProductDetail -> orderProductDetail.setAmount(orderProductDetail.getProduct().getUnitPrice()));
        orderRepository.save(orders);
        orderProductDetailRepository.saveAll(orderProductDetailsList);
        return new ResponseEntity<>(new ApiResponse(true,"Order has been added "+orders.getOrderId()),HttpStatus.OK);
    }

    @Override
    public ResponseEntity<List<ShowOrderDto>> getOrderList(String token) {
        autheticateToken.authenticate(token);
        User user = autheticateToken.getUser(token);
        List<ShowOrderDto> orderDtoList = new ArrayList<>();
        List<Orders> orderList=orderRepository.findAllByUser(user);

        for(Orders orders : orderList){
            List<OrderProductDto> orderProductDtoList = new ArrayList<>();
            for (OrderProductDetail orderProductDetail : orderProductDetailRepository.findAllByOrders(orders)){
                orderProductDtoList.add(new OrderProductDto(orderProductDetail));
            }
            SimpleDateFormat DateFor = new SimpleDateFormat("dd/MM/yyyy");
            String stringDate= DateFor.format(orders.getCreatedDate());
            orderDtoList.add(new ShowOrderDto(orders.getOrderId(),
                    orderProductDtoList,
                    new UserDetails(orders.getUser()),
                    orders.getTotalAmount(),
                    orders.getStatus(),
                    stringDate,
                    orderProductDtoList.size()
                    ));
        }
        return new ResponseEntity<>(orderDtoList,HttpStatus.OK);
    }

    //admin
    @Override
    public ResponseEntity<List<ShowOrderDto>> getOrderListById(Long id) {
        User user = new User();
        user.setId(id);
        List<ShowOrderDto> orderDtoList = new ArrayList<>();
        List<Orders> orderList=orderRepository.findAllByUser(user);
        for(Orders orders : orderList){
            List<OrderProductDto> orderProductDtoList = new ArrayList<>();
            for (OrderProductDetail orderProductDetail : orderProductDetailRepository.findAllByOrders(orders)){
                orderProductDtoList.add(new OrderProductDto(orderProductDetail));
            }

            SimpleDateFormat DateFor = new SimpleDateFormat("dd/MM/yyyy");
            String stringDate= DateFor.format(orders.getCreatedDate());

            orderDtoList.add(new ShowOrderDto(orders.getOrderId(),
                    orderProductDtoList,
                    new UserDetails(orders.getUser()),
                    orders.getTotalAmount(),
                    orders.getStatus(),
                    stringDate,
                    orderProductDtoList.size()
            ));
        }
        return new ResponseEntity<>(orderDtoList,HttpStatus.OK);
    }

    //admin
    @Override
    public ResponseEntity<?> getOrderGraph(Long userid) {
        List<String> monthList = Arrays.asList("January","February","March","April","May","June","July","August","September","October","November","December");
        Map<String,Double> mapdata =new HashMap<>();
        List<ShowOrderDto> showOrderDtoList =orderDao.getOrderListById(userid);
        for(ShowOrderDto order : showOrderDtoList) {
            Date date = new Date(order.getDate());
            String month = monthList.get(date.getMonth());
            if (mapdata.containsKey(month)) {
                mapdata.put(month, mapdata.get(month) + order.getAmount());
            } else {
                mapdata.put(month, order.getAmount());
            }
        }
        return new ResponseEntity<>(mapdata,HttpStatus.OK);
    }

    @Override
    public ResponseEntity<?> getOrderList() {
        return new ResponseEntity<OrderList>(orderDao.getOrderList(),HttpStatus.OK);
    }
}
