package com.crm.dto;

import lombok.Data;

@Data
public class FollowQuery {
    private Integer current = 1;
    private Integer size = 10;
    private Integer customerId;
}
