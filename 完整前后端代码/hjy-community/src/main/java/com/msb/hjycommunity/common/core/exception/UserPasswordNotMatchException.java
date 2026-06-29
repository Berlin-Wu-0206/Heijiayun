package com.msb.hjycommunity.common.core.exception;

/**
 * 用户密码不正确异常类
 * @author Berlin
 **/
public class UserPasswordNotMatchException extends CustomException {

    public UserPasswordNotMatchException() {
        super(400,"用户不存在/密码错误");
    }
}
