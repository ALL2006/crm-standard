package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@TableName("crm_customer_grade")
public class CustomerGrade {

    @TableId(type = IdType.AUTO)
    private Integer gradeId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("customer_grade")
    private Integer customerGrade;

    @TableField("transaction_amount")
    private BigDecimal transactionAmount;

    @TableField("cooperation_times")
    private Integer cooperationTimes;

    @TableField("follow_priority")
    private Integer followPriority;

    @TableField("rights_annotation")
    private String rightsAnnotation;

    @TableField("grade_standard")
    private String gradeStandard;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
