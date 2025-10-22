package com.xcc.com.portal.controller;

import com.xcc.com.portal.exception.ServiceException;
import com.xcc.com.portal.model.User;
import com.xcc.com.portal.service.IUserService;
import com.xcc.com.portal.vo.RegisterVo;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import javax.servlet.http.HttpSession;
import java.io.File;
import java.io.IOException;
import java.util.UUID;

@RestController
@RequestMapping("/v1")
@Slf4j
public class UserController {

    @Autowired
    IUserService userService;

    @GetMapping("/logout")
    public int logout(HttpSession session){
        session.removeAttribute("user");
        return 1;
    }

    @GetMapping("/checkLogin")
    public User checkLogin(HttpSession session){
        User user = (User) session.getAttribute("user");
        System.out.println(user);
        return user;
    }

    @Value("${comm.resource.profile.path}")
    private File resourceFile;

    @PostMapping("/login")
    public int login(User user, HttpSession session) {
        String username = user.getUsername();
        String password = user.getPassword();
        if (userService.getPwdByUsername(username)==null){
            return 2;//用户名不存在
        }
        if (!password.equals(userService.getPwdByUsername(username))){
            return 1;//密码错误
        }
        User u = userService.findUserByUsername(username);
        //存到session中
        session.setAttribute("user",u);

        System.out.println(u);
        return 0;//登录成功
    }

    @PostMapping("/reg")
    public String reg(MultipartFile picFile,@Validated RegisterVo registerVo, BindingResult result) throws IOException {
        log.debug("接收到的信息:{}",registerVo);
        if (!resourceFile.exists()){//如果该文件夹不存在,则在磁盘创建
            resourceFile.mkdirs();
        }
        if (result.hasErrors()){
            String msg = result.getFieldError().getDefaultMessage();
            return msg;
        }
        try{
            //上传头像
            String fileName = picFile.getOriginalFilename();//取源文件名
            String suffix = fileName.substring(fileName.lastIndexOf("."));//取后缀名
            fileName = UUID.randomUUID()+suffix;//唯一文件名
            String filePath = resourceFile+"/"+fileName;
            picFile.transferTo(new File(filePath));
            registerVo.setUrl("/"+fileName);
            System.out.println(registerVo);
            userService.register(registerVo);
            return "ok";

        }catch (ServiceException e){
            log.error("注册失败");
            return e.getMessage();
        }

    }

}
