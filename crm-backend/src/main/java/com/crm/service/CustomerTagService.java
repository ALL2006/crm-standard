package com.crm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.entity.CustomerTag;

import java.util.List;

public interface CustomerTagService extends IService<CustomerTag> {

    List<CustomerTag> getTagsByCustomerId(Integer customerId);

    void addTag(CustomerTag tag);

    void removeTag(Integer tagId);
}
