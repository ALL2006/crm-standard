package com.crm.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.IService;
import com.crm.dto.CustomerQuery;
import com.crm.entity.Customer;

import java.util.List;

public interface CustomerService extends IService<Customer> {

    IPage<Customer> getCustomerPage(CustomerQuery query);

    Customer getCustomerById(Integer id);

    Integer createCustomer(Customer customer);

    void updateCustomer(Customer customer);

    void deleteCustomer(Integer id);

    List<Customer> getAllCustomers();
}
