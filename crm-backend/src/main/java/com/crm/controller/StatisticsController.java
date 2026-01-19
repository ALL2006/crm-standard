package com.crm.controller;

import com.crm.dto.StatisticsData;
import com.crm.service.StatisticsService;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

@RestController
@RequestMapping("/statistics")
public class StatisticsController {

    @Resource
    private StatisticsService statisticsService;

    @GetMapping("/overview")
    public Result<StatisticsData> getStatisticsData() {
        return Result.success(statisticsService.getStatisticsData());
    }
}
