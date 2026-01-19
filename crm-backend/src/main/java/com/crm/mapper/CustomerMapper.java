package com.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.crm.entity.Customer;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface CustomerMapper extends BaseMapper<Customer> {

    @Select("<script>" +
            "SELECT c.*, s.salesman_name as create_salesman_name " +
            "FROM crm_customer c " +
            "LEFT JOIN sys_salesman s ON c.create_salesman_id = s.salesman_id " +
            "WHERE 1=1 " +
            "<if test='customerName != null and customerName != \"\"'>" +
            "AND c.customer_name LIKE CONCAT('%', #{customerName}, '%') " +
            "</if>" +
            "<if test='customerType != null'>" +
            "AND c.customer_type = #{customerType} " +
            "</if>" +
            "<if test='createSalesmanId != null'>" +
            "AND c.create_salesman_id = #{createSalesmanId} " +
            "</if>" +
            "ORDER BY c.create_time DESC" +
            "</script>")
    IPage<Customer> selectCustomerPageWithSalesman(Page<Customer> page,
                                                    @Param("customerName") String customerName,
                                                    @Param("customerType") Integer customerType,
                                                    @Param("createSalesmanId") Integer createSalesmanId);

    @Select("SELECT * FROM crm_customer WHERE archive_status = 1 ORDER BY customer_name")
    List<Customer> selectArchivedCustomers();
}
