package com.crm.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.dto.FollowQuery;
import com.crm.entity.FollowRecord;
import com.crm.exception.BusinessException;
import com.crm.mapper.FollowRecordMapper;
import com.crm.service.FollowRecordService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class FollowRecordServiceImpl extends ServiceImpl<FollowRecordMapper, FollowRecord> implements FollowRecordService {

    @Resource
    private FollowRecordMapper followRecordMapper;

    @Override
    public IPage<FollowRecord> getFollowRecordPage(FollowQuery query) {
        Page<FollowRecord> page = new Page<>(query.getCurrent(), query.getSize());
        return followRecordMapper.selectFollowRecordPageWithDetails(page, query.getCustomerId());
    }

    @Override
    public List<FollowRecord> getFollowRecordsByCustomerId(Integer customerId) {
        return lambdaQuery()
                .eq(FollowRecord::getCustomerId, customerId)
                .orderByDesc(FollowRecord::getFollowTime)
                .list();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createFollowRecord(FollowRecord followRecord) {
        save(followRecord);
        return followRecord.getFollowId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateFollowRecord(FollowRecord followRecord) {
        FollowRecord existRecord = getById(followRecord.getFollowId());
        if (existRecord == null) {
            throw new BusinessException("跟进记录不存在");
        }
        updateById(followRecord);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteFollowRecord(Integer id) {
        FollowRecord record = getById(id);
        if (record == null) {
            throw new BusinessException("跟进记录不存在");
        }
        removeById(id);
    }
}
