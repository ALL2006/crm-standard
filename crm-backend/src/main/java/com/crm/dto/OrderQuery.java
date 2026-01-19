package com.crm.dto;

import lombok.Data;

@Data
public class OrderQuery {

    private Integer current = 1;

    private Integer size = 10;

    private String orderNo;

    private String customerName;

    private String orderStatus;
}
