package com.crm.entity;

import com.baomidou.mybatisplus.annotation.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@TableName("sys_operation_log")
public class OperationLog {

    @TableId(type = IdType.AUTO)
    private Integer logId;

    @TableField("operator_id")
    private Integer operatorId;

    @TableField("operator_name")
    private String operatorName;

    @TableField("operation_module")
    private String operationModule;

    @TableField("operation_type")
    private String operationType;

    @TableField("operation_content")
    private String operationContent;

    @TableField("operation_ip")
    private String operationIp;

    @TableField("operation_time")
    private LocalDateTime operationTime;

    @TableField("operation_status")
    private Integer operationStatus;
}
