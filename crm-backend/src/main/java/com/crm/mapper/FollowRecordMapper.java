package com.crm.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.crm.entity.FollowRecord;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface FollowRecordMapper extends BaseMapper<FollowRecord> {

    @Select("<script>" +
            "SELECT f.*, c.customer_name, s.salesman_name as follow_salesman_name " +
            "FROM crm_follow_record f " +
            "LEFT JOIN crm_customer c ON f.customer_id = c.customer_id " +
            "LEFT JOIN sys_salesman s ON f.follow_salesman_id = s.salesman_id " +
            "WHERE 1=1 " +
            "<if test='customerId != null'>" +
            "AND f.customer_id = #{customerId} " +
            "</if>" +
            "ORDER BY f.follow_time DESC" +
            "</script>")
    IPage<FollowRecord> selectFollowRecordPageWithDetails(Page<FollowRecord> page,
                                                           @Param("customerId") Integer customerId);
}
