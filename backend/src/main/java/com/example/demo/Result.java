package com.example.demo;

public class Result<T> {
    private T data;//实际数据，比如token
    private  Integer code;//状态码：200成功，400失败
    private String msg;//提示信息

    public static <T> Result<T> success(T data) {
        Result<T> result = new Result<>();
        result.setCode(200);  
        result.setMsg("操作成功");
        result.setData(data);
        return result;
    }
    //失败时的快捷方法
    public static <T> Result<T> error(Integer code, String msg) {
        Result<T> result = new Result<>();
        result.setCode(code);
        result.setMsg(msg);
        return result;
    }
    //生成getter和setter方法
    public T getData() {
        return data;
    }
    public void setData(T data) {
        this.data = data;
    }
    public Integer getCode() {
        return code;
    }
    public void setCode(Integer code) {
        this.code = code;
    }
    public String getMsg() {
        return msg;
    }
    public void setMsg(String msg) {
        this.msg = msg;
    }
}
