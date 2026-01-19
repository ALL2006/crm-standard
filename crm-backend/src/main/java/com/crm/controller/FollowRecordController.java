package com.crm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.dto.FollowQuery;
import com.crm.entity.FollowRecord;
import com.crm.service.FollowRecordService;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/follow")
public class FollowRecordController {

    @Resource
    private FollowRecordService followRecordService;

    @GetMapping("/page")
    public Result<IPage<FollowRecord>> getFollowRecordPage(FollowQuery query) {
        return Result.success(followRecordService.getFollowRecordPage(query));
    }

    @GetMapping("/customer/{customerId}")
    public Result<List<FollowRecord>> getFollowRecordsByCustomerId(@PathVariable Integer customerId) {
        return Result.success(followRecordService.getFollowRecordsByCustomerId(customerId));
    }

    @PostMapping
    public Result<Integer> createFollowRecord(@RequestBody FollowRecord followRecord) {
        Integer id = followRecordService.createFollowRecord(followRecord);
        return Result.success("跟进记录创建成功", id);
    }

    @PutMapping
    public Result<Void> updateFollowRecord(@RequestBody FollowRecord followRecord) {
        followRecordService.updateFollowRecord(followRecord);
        return Result.success("跟进记录更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteFollowRecord(@PathVariable Integer id) {
        followRecordService.deleteFollowRecord(id);
        return Result.success("跟进记录删除成功", null);
    }
}
