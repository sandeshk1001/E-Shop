package com.example.shop.comman;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ApiResponse {
    private final Boolean success;
    private final String message;

    public String getTimestamp(){
        return LocalDate.now().toString();
    }
}
