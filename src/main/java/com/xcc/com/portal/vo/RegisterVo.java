package com.xcc.com.portal.vo;

import lombok.Data;
import lombok.experimental.Accessors;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import java.io.Serializable;

@Data
@Accessors(chain = true)
public class RegisterVo implements Serializable {
    @NotBlank(message = "用户名不能为空!")
    @Pattern(regexp = "^\\w{2,20}$",message = "用户名格式错误!请输入2~12个字符!")
    private String username;
    @NotBlank(message = "昵称不能为空!")
    private String nickname;
    @NotBlank(message = "密码不能为空!")
    @Pattern(regexp = "^\\w{2,20}$",message = "密码格式错误!请输入2~20个字符!")
    private String password;
//    @NotBlank(message = "请再次确认密码!")
    private String confirm;
    private String url;
}
