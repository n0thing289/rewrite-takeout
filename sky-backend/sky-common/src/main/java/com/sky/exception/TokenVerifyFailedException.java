package com.sky.exception;


public class TokenVerifyFailedException extends BaseException{
    public TokenVerifyFailedException() {
    }

    public TokenVerifyFailedException(String msg) {
        super(msg);
    }
}
