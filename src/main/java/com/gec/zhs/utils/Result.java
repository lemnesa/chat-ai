package com.gec.zhs.utils;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
public class Result<T> {
    //返回码
    private Integer code;

    //返回消息
    public String message;

    //返回数据
    private T data;

    public Integer getCode() {
        return code;
    }

    public void setCode(Integer code) {
        this.code = code;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Result(){}

    //返回数据的方法  带参构造
    protected static<T> Result<T> build(T data){
        Result<T> tResult = new Result<>();
        if(data!=null){
            tResult.setData(data);
        }
        return tResult;
    }

    //返回数据 完成参数
    public static <T>Result<T> build(T body,Integer code,String message){
        Result<T> result = build(body);
        result.setCode(code);
        result.setMessage(message);
        return result;
    }

    //如果message和code分装在enum中
    public static <T>Result<T> build(T body,ResultCodeEnum resultCodeEnum){
        Result<T> result = build(body);
        result.setCode(resultCodeEnum.getCode());
        result.setMessage(resultCodeEnum.getMessage());
        return result;
    }

    public static <T>Result<T> ok() {
        return Result.ok(null);
    }

    public static <T> Result<T> fail(){
        return Result.fail(null);
    }

    /**
     * 定义操作成功的的返回的信息
     */
    public static <T> Result<T> ok(T data){
        Result<T> result = build(data);
        return build(data,ResultCodeEnum.SUCCESS);
    }


    /**
     * 定义操作失败的的返回的信息
     */
    public static <T> Result<T> fail(T data){
        Result<T> build = build(data);
        return build(data,ResultCodeEnum.FAIL);
    }

    public Result<T> message(String msg){
        this.setMessage(msg);
        return this;
    }

    public Result<T> code(Integer code){
        this.setCode(code);
        return this;
    }

}

