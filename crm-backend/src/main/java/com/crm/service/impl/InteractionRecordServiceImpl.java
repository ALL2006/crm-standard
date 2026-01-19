package com.crm.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.entity.InteractionRecord;
import com.crm.mapper.InteractionRecordMapper;
import com.crm.service.InteractionRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class InteractionRecordServiceImpl extends ServiceImpl<InteractionRecordMapper, InteractionRecord> implements InteractionRecordService {

    @Override
    public List<InteractionRecord> getInteractionsByCustomerId(Integer customerId) {
        return lambdaQuery()
                .eq(InteractionRecord::getCustomerId, customerId)
                .orderByDesc(InteractionRecord::getInteractionTime)
                .list();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createInteraction(InteractionRecord interaction) {
        save(interaction);
        return interaction.getInteractionId();
    }
}
