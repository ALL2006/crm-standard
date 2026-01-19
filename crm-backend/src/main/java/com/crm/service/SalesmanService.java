package com.crm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.dto.LoginRequest;
import com.crm.dto.LoginResponse;
import com.crm.entity.Salesman;

public interface SalesmanService extends IService<Salesman> {

    LoginResponse login(LoginRequest loginRequest);

    Salesman getCurrentSalesman(Integer salesmanId);
}
