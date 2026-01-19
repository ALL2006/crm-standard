package com.crm.controller;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.crm.dto.CustomerQuery;
import com.crm.entity.Customer;
import com.crm.service.CustomerService;
import com.crm.utils.Result;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import java.util.List;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    @Resource
    private CustomerService customerService;

    @GetMapping("/page")
    public Result<IPage<Customer>> getCustomerPage(CustomerQuery query) {
        return Result.success(customerService.getCustomerPage(query));
    }

    @GetMapping("/{id}")
    public Result<Customer> getCustomerById(@PathVariable Integer id) {
        return Result.success(customerService.getCustomerById(id));
    }

    @PostMapping
    public Result<Integer> createCustomer(@RequestBody Customer customer) {
        Integer id = customerService.createCustomer(customer);
        return Result.success("客户创建成功", id);
    }

    @PutMapping
    public Result<Void> updateCustomer(@RequestBody Customer customer) {
        customerService.updateCustomer(customer);
        return Result.success("客户更新成功", null);
    }

    @DeleteMapping("/{id}")
    public Result<Void> deleteCustomer(@PathVariable Integer id) {
        customerService.deleteCustomer(id);
        return Result.success("客户删除成功", null);
    }

    @GetMapping("/all")
    public Result<List<Customer>> getAllCustomers() {
        return Result.success(customerService.getAllCustomers());
    }
}
