package com.itheima.controller.utils;

import lombok.Data;


@Data
public class Return {
    private boolean flag;
    private Object data;
    private String msg;


    public Return(){}

    public Return(Boolean flag){
        this.flag = flag;
    }

    public Return(boolean flag, Object data) {
        this.flag = flag;
        this.data = data;
    }

    public Return(boolean flag, String msg) {
        this.flag = flag;
        this.msg = msg;
    }
}
