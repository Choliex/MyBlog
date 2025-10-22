package com.xcc.com.portal.service.impl;

import com.xcc.com.portal.exception.ServiceException;
import com.xcc.com.portal.mapper.UserMapper;
import com.xcc.com.portal.model.User;
import com.xcc.com.portal.service.IUserService;
import com.xcc.com.portal.vo.RegisterVo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserServiceImpl implements IUserService {
    @Autowired
    UserMapper userMapper;

    @Override
    public String getPwdByUsername(String username) {
        User user = userMapper.findUserByUsername(username);
        if (user==null){
            return null;
        }
        return user.getPassword();
    }

    @Override
    public void register(RegisterVo registerVo) {
        User user = userMapper.findUserByUsername(registerVo.getUsername());
        if (user!=null){//数据库中已经存在该用户名
//            return 2;//返回用户名已存在
            throw new ServiceException("用户名已经存在!");
        }
        //否则用户名不存在,可以注册
        //开始将数据写入数据库
        User u = new User().setUsername(registerVo.getUsername())
                .setNickname(registerVo.getUsername())
                .setPassword(registerVo.getPassword())
                .setUrl(registerVo.getUrl());
        System.out.println(user);
        int num = userMapper.insert(u);
        if (num!=1){
            throw new ServiceException("数据库繁忙!");
        }
    }

    @Override
    public User findUserByUsername(String username) {
        return userMapper.findUserByUsername(username);
    }

}
