package com.crm.dto;

import lombok.Data;

@Data
public class CustomerQuery {
    private Integer current = 1;
    private Integer size = 10;
    private String customerName;
    private Integer customerType;
    private Integer createSalesmanId;
}
