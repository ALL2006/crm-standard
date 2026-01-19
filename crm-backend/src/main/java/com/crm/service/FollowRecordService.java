package com.crm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.dto.FollowQuery;
import com.crm.entity.FollowRecord;

import java.util.List;

public interface FollowRecordService extends IService<FollowRecord> {

    IPage<FollowRecord> getFollowRecordPage(FollowQuery query);

    List<FollowRecord> getFollowRecordsByCustomerId(Integer customerId);

    Integer createFollowRecord(FollowRecord followRecord);

    void updateFollowRecord(FollowRecord followRecord);

    void deleteFollowRecord(Integer id);
}
