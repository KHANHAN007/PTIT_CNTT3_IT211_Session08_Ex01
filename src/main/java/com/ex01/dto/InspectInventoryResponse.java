package com.ex01.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class InspectInventoryResponse {
    private Long totalQuantity;
    private Double totalValue;
}