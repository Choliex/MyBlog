package com.xcc.com.portal.service;

import com.xcc.com.portal.mapper.UserMapper;
import com.xcc.com.portal.model.User;
import com.xcc.com.portal.vo.RegisterVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;


public interface IUserService {
    //根据用户名查密码
    String getPwdByUsername(String username);
    //注册用户
    void register(RegisterVo registerVo);

    //根据用户名查用户全部信息
    User findUserByUsername(String username);
}
