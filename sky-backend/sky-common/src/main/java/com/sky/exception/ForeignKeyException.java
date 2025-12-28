package com.sky.exception;

public class ForeignKeyException extends BaseException{
    public ForeignKeyException() {
        super();
    }

    public ForeignKeyException(String msg) {
        super(msg);
    }
}
