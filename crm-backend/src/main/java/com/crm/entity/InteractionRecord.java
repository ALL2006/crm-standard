package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_interaction_record")
public class InteractionRecord {

    @TableId(type = IdType.AUTO)
    private Integer interactionId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("interaction_salesman_id")
    private Integer interactionSalesmanId;

    @TableField("interaction_type")
    private Integer interactionType;

    @TableField("interaction_content")
    private String interactionContent;

    @TableField("interaction_time")
    private LocalDateTime interactionTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
