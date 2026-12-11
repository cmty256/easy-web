package com.chenmeng.project.model.dto.user;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.io.Serializable;

/**
 * 用户登录请求体
 *
 * @author chenmeng
 * @date 2023/06/19
 */
@Data
public class UserLoginRequest implements Serializable {

    /**
     * 用户帐户
     */
    @NotBlank(message = "用户账号不能为空")
    private String userAccount;

    /**
     * 用户密码
     */
    @NotBlank(message = "密码不能为空")
    private String userPassword;

    private static final long serialVersionUID = 1L;
}
