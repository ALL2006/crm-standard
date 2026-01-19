package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_customer_tag")
public class CustomerTag {

    @TableId(type = IdType.AUTO)
    private Integer tagId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("tag_name")
    private String tagName;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
