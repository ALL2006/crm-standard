package com.crm.service.impl;

import com.crm.dto.StatisticsData;
import com.crm.entity.Customer;
import com.crm.entity.FollowRecord;
import com.crm.service.*;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class StatisticsServiceImpl implements StatisticsService {

    @Resource
    private CustomerService customerService;

    @Resource
    private FollowRecordService followRecordService;

    @Override
    public StatisticsData getStatisticsData() {
        StatisticsData data = new StatisticsData();

        // 概览数据
        Integer totalCustomers = (int) (long) customerService.lambdaQuery()
                .count();
        Integer totalFollows = (int) (long) followRecordService.lambdaQuery()
                .count();
        Integer formalCustomers = (int) (long) customerService.lambdaQuery()
                .eq(Customer::getCustomerType, 1)
                .count();
        Integer loyalCustomers = (int) (long) customerService.lambdaQuery()
                .eq(Customer::getCustomerType, 2)
                .count();

        data.setOverview(new StatisticsData.Overview(
                totalCustomers,
                totalFollows,
                formalCustomers,
                loyalCustomers
        ));

        // 客户类型统计
        List<StatisticsData.TypeCountData> customerTypeList = new ArrayList<>();
        customerTypeList.add(new StatisticsData.TypeCountData(0, "潜在客户",
                (int) (long) customerService.lambdaQuery().eq(Customer::getCustomerType, 0).count()));
        customerTypeList.add(new StatisticsData.TypeCountData(1, "正式客户",
                (int) (long) customerService.lambdaQuery().eq(Customer::getCustomerType, 1).count()));
        customerTypeList.add(new StatisticsData.TypeCountData(2, "忠诚客户",
                (int) (long) customerService.lambdaQuery().eq(Customer::getCustomerType, 2).count()));
        data.setCustomerTypeList(customerTypeList);

        // 来源渠道统计
        List<StatisticsData.ChannelCountData> sourceChannelList = new ArrayList<>();
        String[] channels = {"线上", "线下", "转介绍", "投放"};
        for (int i = 0; i < channels.length; i++) {
            int channel = i;
            sourceChannelList.add(new StatisticsData.ChannelCountData(
                    channel,
                    channels[i],
                    (int) (long) customerService.lambdaQuery().eq(Customer::getSourceChannel, channel).count()
            ));
        }
        data.setSourceChannelList(sourceChannelList);

        // 跟进状态统计
        List<StatisticsData.StatusCountData> followStatusList = new ArrayList<>();
        String[] statuses = {"待跟进", "跟进中", "已成交", "已流失", "暂停跟进"};
        for (int i = 0; i < statuses.length; i++) {
            int status = i;
            followStatusList.add(new StatisticsData.StatusCountData(
                    status,
                    statuses[i],
                    (int) (long) followRecordService.lambdaQuery().eq(FollowRecord::getFollowStatus, status).count()
            ));
        }
        data.setFollowStatusList(followStatusList);

        return data;
    }
}
