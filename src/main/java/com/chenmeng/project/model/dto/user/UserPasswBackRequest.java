package com.chenmeng.project.model.dto.user;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户密码找回请求体
 *
 * @author 沉梦
 */
@Data
public class UserPasswBackRequest implements Serializable {

    /**
     * 用户帐户
     */
    @NotBlank(message = "用户账号不能为空")
    private String userAccount;

    /**
     * 电子邮件
     */
    @NotBlank(message = "邮箱不能为空")
    @Email(message = "邮箱格式不正确")
    private String email;

    /**
     * 新密码
     */
    @NotBlank(message = "新密码不能为空")
    @Size(min = 8, message = "新密码不能少于 8 位")
    private String newPassword;

    /**
     * 确认密码
     */
    @NotBlank(message = "确认密码不能为空")
    private String confirmPassword;
}
