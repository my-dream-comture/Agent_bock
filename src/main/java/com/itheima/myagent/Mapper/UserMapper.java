package com.itheima.myagent.Mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itheima.myagent.modal.entity.User;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface UserMapper extends BaseMapper<User> {
}
