package com.order_service.order_service.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponseDTO {

    private long order_Id;
    private long product_Id;
    private int quantity;
    private double total_Price;

    private String product_Name;
    private Double product_Price;
}
