package com.crm.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.entity.CustomerTag;
import com.crm.mapper.CustomerTagMapper;
import com.crm.service.CustomerTagService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CustomerTagServiceImpl extends ServiceImpl<CustomerTagMapper, CustomerTag> implements CustomerTagService {

    @Override
    public List<CustomerTag> getTagsByCustomerId(Integer customerId) {
        return lambdaQuery()
                .eq(CustomerTag::getCustomerId, customerId)
                .list();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void addTag(CustomerTag tag) {
        save(tag);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeTag(Integer tagId) {
        removeById(tagId);
    }
}
