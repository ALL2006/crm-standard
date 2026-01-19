package com.crm.controller;

import com.crm.entity.CustomerTag;
import com.crm.service.CustomerTagService;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/customer-tag")
public class CustomerTagController {

    @Resource
    private CustomerTagService customerTagService;

    @GetMapping("/customer/{customerId}")
    public Result<List<CustomerTag>> getTagsByCustomerId(@PathVariable Integer customerId) {
        return Result.success(customerTagService.getTagsByCustomerId(customerId));
    }

    @PostMapping
    public Result<Void> addTag(@RequestBody CustomerTag tag) {
        customerTagService.addTag(tag);
        return Result.success("标签添加成功", null);
    }

    @DeleteMapping("/{tagId}")
    public Result<Void> removeTag(@PathVariable Integer tagId) {
        customerTagService.removeTag(tagId);
        return Result.success("标签删除成功", null);
    }
}
