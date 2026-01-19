package com.crm.controller;

import com.crm.dto.LoginRequest;
import com.crm.dto.LoginResponse;
import com.crm.service.SalesmanService;
import com.crm.utils.Result;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Resource
    private SalesmanService salesmanService;

    @PostMapping("/login")
    public Result<LoginResponse> login(@Validated @RequestBody LoginRequest loginRequest) {
        LoginResponse response = salesmanService.login(loginRequest);
        return Result.success("登录成功", response);
    }
}
