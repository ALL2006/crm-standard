package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_follow_record")
public class FollowRecord {

    @TableId(type = IdType.AUTO)
    private Integer followId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("follow_salesman_id")
    private Integer followSalesmanId;

    @TableField("follow_time")
    private LocalDateTime followTime;

    @TableField("follow_method")
    private Integer followMethod;

    @TableField("follow_content")
    private String followContent;

    @TableField("customer_demand")
    private String customerDemand;

    @TableField("follow_plan")
    private String followPlan;

    @TableField("follow_status")
    private Integer followStatus;

    @TableField("loss_reason")
    private String lossReason;

    @TableField("reminder_time")
    private LocalDateTime reminderTime;

    @TableField("attachment_url")
    private String attachmentUrl;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;

    // 关联字段
    @TableField(exist = false)
    private String customerName;

    @TableField(exist = false)
    private String followSalesmanName;
}
