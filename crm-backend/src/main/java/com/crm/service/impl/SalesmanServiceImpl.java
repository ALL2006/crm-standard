package com.crm.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.dto.LoginRequest;
import com.crm.dto.LoginResponse;
import com.crm.entity.Salesman;
import com.crm.exception.BusinessException;
import com.crm.mapper.SalesmanMapper;
import com.crm.service.SalesmanService;
import com.crm.utils.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Service
public class SalesmanServiceImpl extends ServiceImpl<SalesmanMapper, Salesman> implements SalesmanService {

    @Resource
    private PasswordEncoder passwordEncoder;

    @Resource
    private JwtUtil jwtUtil;

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        Salesman salesman = lambdaQuery()
                .eq(Salesman::getEmployeeNo, loginRequest.getEmployeeNo())
                .one();

        if (salesman == null) {
            throw new BusinessException("工号不存在");
        }

        if (salesman.getAccountStatus() == 0) {
            throw new BusinessException("账户已被禁用");
        }

        // 数据库中的密码是MD5加密的 (e10adc3949ba59abbe56e057f20f883e = 123456)
        if (!salesman.getPassword().equals(md5Encrypt(loginRequest.getPassword()))) {
            throw new BusinessException("密码错误");
        }

        String token = jwtUtil.generateToken(
                salesman.getSalesmanId().longValue(),
                salesman.getEmployeeNo(),
                salesman.getRoleType() == 1 ? "ADMIN" : "USER"
        );

        LoginResponse.UserInfo userInfo = new LoginResponse.UserInfo(
                salesman.getSalesmanId(),
                salesman.getEmployeeNo(),
                salesman.getSalesmanName(),
                salesman.getDepartment(),
                salesman.getRoleType(),
                salesman.getContactPhone()
        );

        return new LoginResponse(token, userInfo);
    }

    @Override
    public Salesman getCurrentSalesman(Integer salesmanId) {
        Salesman salesman = getById(salesmanId);
        if (salesman == null) {
            throw new BusinessException("销售人员不存在");
        }
        salesman.setPassword(null);
        return salesman;
    }

    private String md5Encrypt(String password) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] array = md.digest(password.getBytes());
            StringBuilder sb = new StringBuilder();
            for (byte b : array) {
                sb.append(Integer.toHexString((b & 0xFF) | 0x100).substring(1, 3));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
            return password;
        }
    }
}
