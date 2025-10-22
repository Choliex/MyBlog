package com.xcc.com.portal.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.xcc.com.portal.model.User;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;
import org.springframework.stereotype.Repository;

@Repository//该注解用来解决Autowired的报错问题----Autowired(required=false)
public interface UserMapper extends BaseMapper<User> {
    //BaseMapper是MybatisPlus提供的特殊接口,要是用MybatisPlus必须加此继承
    //BaseMapper包含了最基本的增删改查方法
    @Select("select * from user where username=#{username}")
    User findUserByUsername(String username);

    /*@Select("select id from user where username=#{username}")
    Integer findIdByUsername(String username);*/
}
