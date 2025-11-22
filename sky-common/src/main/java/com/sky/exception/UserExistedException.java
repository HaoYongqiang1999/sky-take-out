package com.sky.exception;

/**
 * 账号被锁定异常
 */
public class UserExistedException extends BaseException {

    public UserExistedException() {
    }

    public UserExistedException(String msg) {
        super(msg);
    }

}
