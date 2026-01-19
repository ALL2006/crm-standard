package com.crm.controller;

import com.crm.entity.Salesman;
import com.crm.service.SalesmanService;
import com.crm.utils.JwtUtil;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/salesman")
public class SalesmanController {

    @Resource
    private SalesmanService salesmanService;

    @Resource
    private JwtUtil jwtUtil;

    @GetMapping("/current")
    public Result<Salesman> getCurrentSalesman(HttpServletRequest request) {
        String token = request.getHeader("Authorization");
        if (token != null && token.startsWith("Bearer ")) {
            token = token.substring(7);
            Long userId = jwtUtil.getUserIdFromToken(token);
            return Result.success(salesmanService.getCurrentSalesman(userId.intValue()));
        }
        return Result.unauthorized();
    }
}
