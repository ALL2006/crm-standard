package com.crm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.entity.InteractionRecord;

import java.util.List;

public interface InteractionRecordService extends IService<InteractionRecord> {

    List<InteractionRecord> getInteractionsByCustomerId(Integer customerId);

    Integer createInteraction(InteractionRecord interaction);
}
