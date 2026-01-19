package com.crm.service.impl;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.crm.dto.CustomerQuery;
import com.crm.entity.Customer;
import com.crm.exception.BusinessException;
import com.crm.mapper.CustomerMapper;
import com.crm.service.CustomerService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

@Service
public class CustomerServiceImpl extends ServiceImpl<CustomerMapper, Customer> implements CustomerService {

    @Resource
    private CustomerMapper customerMapper;

    @Override
    public IPage<Customer> getCustomerPage(CustomerQuery query) {
        Page<Customer> page = new Page<>(query.getCurrent(), query.getSize());
        return customerMapper.selectCustomerPageWithSalesman(page,
                query.getCustomerName(),
                query.getCustomerType(),
                query.getCreateSalesmanId());
    }

    @Override
    public Customer getCustomerById(Integer id) {
        Customer customer = getById(id);
        if (customer == null) {
            throw new BusinessException("客户不存在");
        }
        return customer;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer createCustomer(Customer customer) {
        save(customer);
        return customer.getCustomerId();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void updateCustomer(Customer customer) {
        Customer existCustomer = getById(customer.getCustomerId());
        if (existCustomer == null) {
            throw new BusinessException("客户不存在");
        }
        updateById(customer);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void deleteCustomer(Integer id) {
        Customer customer = getById(id);
        if (customer == null) {
            throw new BusinessException("客户不存在");
        }
        removeById(id);
    }

    @Override
    public List<Customer> getAllCustomers() {
        return lambdaQuery()
                .orderByAsc(Customer::getCustomerName)
                .list();
    }
}
