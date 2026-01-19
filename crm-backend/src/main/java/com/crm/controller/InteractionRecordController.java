package com.crm.controller;

import com.crm.entity.InteractionRecord;
import com.crm.service.InteractionRecordService;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/interaction")
public class InteractionRecordController {

    @Resource
    private InteractionRecordService interactionRecordService;

    @GetMapping("/customer/{customerId}")
    public Result<List<InteractionRecord>> getInteractionsByCustomerId(@PathVariable Integer customerId) {
        return Result.success(interactionRecordService.getInteractionsByCustomerId(customerId));
    }

    @PostMapping
    public Result<Integer> createInteraction(@RequestBody InteractionRecord interaction) {
        Integer id = interactionRecordService.createInteraction(interaction);
        return Result.success("互动记录创建成功", id);
    }
}
