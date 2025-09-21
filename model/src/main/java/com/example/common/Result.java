package com.example.common;

import lombok.Data;

@Data
public class Result {
    private String code;
    private String message;
    private Object data;
    public static Result success(Object data){
        Result result = new Result();
        result.setCode("200");
        result.setMessage("成功");
        result.setData(data);
        return result;
    }
    public static Result error(String code,String message){
        Result result = new Result();
        result.setCode(code);
        result.setMessage(message);
        result.setData(null);
        return result;
    }
    public static Result error(String message){
        return error("500",message);
    }
}
