package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("crm_feedback_process")
public class FeedbackProcess {

    @TableId(type = IdType.AUTO)
    private Integer feedbackId;

    @TableField("interaction_id")
    private Integer interactionId;

    @TableField("customer_id")
    private Integer customerId;

    @TableField("feedback_content")
    private String feedbackContent;

    @TableField("processor_id")
    private Integer processorId;

    @TableField("process_result")
    private String processResult;

    @TableField("customer_satisfaction")
    private Integer customerSatisfaction;

    @TableField("process_time")
    private LocalDateTime processTime;

    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;
}
