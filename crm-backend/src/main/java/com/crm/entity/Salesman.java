package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_salesman")
public class Salesman {

    @TableId(type = IdType.AUTO)
    private Integer salesmanId;

    @TableField("employee_no")
    private String employeeNo;

    @TableField("password")
    private String password;

    @TableField("salesman_name")
    private String salesmanName;

    @TableField("department")
    private String department;

    @TableField("contact_phone")
    private String contactPhone;

    @TableField("role_type")
    private Integer roleType;

    @TableField("account_status")
    private Integer accountStatus;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;
}
