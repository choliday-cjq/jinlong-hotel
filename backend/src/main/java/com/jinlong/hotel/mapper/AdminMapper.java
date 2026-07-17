package com.jinlong.hotel.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jinlong.hotel.entity.AdminUser;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface AdminMapper extends BaseMapper<AdminUser> {
}
