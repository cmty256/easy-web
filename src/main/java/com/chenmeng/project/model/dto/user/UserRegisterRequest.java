package com.chenmeng.project.model.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户注册请求体
 *
 * @author chenmeng
 * @date 2023/06/18
 */
@Data
public class UserRegisterRequest implements Serializable {

    /**
     * 用户帐户
     */
    @NotBlank(message = "用户账号不能为空")
    @Size(min = 4, message = "用户账号不能少于 4 位")
    private String userAccount;

    /**
     * 电子邮件
     */
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 电话
     */
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    private String phone;

    /**
     * 用户密码
     */
    @NotBlank(message = "密码不能为空")
    @Size(min = 8, message = "密码不能少于 8 位")
    private String userPassword;

    /**
     * 确认密码
     */
    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;

    private static final long serialVersionUID = 1L;
}
