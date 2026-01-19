package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_customer")
public class Customer {

    @TableId(type = IdType.AUTO)
    private Integer customerId;

    @TableField("customer_name")
    private String customerName;

    @TableField("phone")
    private String phone;

    @TableField("wechat")
    private String wechat;

    @TableField("email")
    private String email;

    @TableField("industry")
    private String industry;

    @TableField("customer_type")
    private Integer customerType;

    @TableField("source_channel")
    private Integer sourceChannel;

    @TableField("region")
    private String region;

    @TableField("create_salesman_id")
    private Integer createSalesmanId;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    @TableField("archive_status")
    private Integer archiveStatus;

    // 关联字段
    @TableField(exist = false)
    private String createSalesmanName;

    @TableField(exist = false)
    private java.util.List<CustomerTag> tags;

    @TableField(exist = false)
    private CustomerGrade grade;
}
