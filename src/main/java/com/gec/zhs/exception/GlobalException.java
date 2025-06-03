package com.gec.zhs.exception;


import com.gec.zhs.utils.Result;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@ControllerAdvice
public class GlobalException {


    @ExceptionHandler(Exception.class)
    @ResponseBody
    public Result error(Exception e){
        System.out.println("全局执行...");
        e.printStackTrace();
        return Result.fail().message("执行了全局异常");
    }


    //处理特定异常
    @ExceptionHandler(ArithmeticException.class)
    @ResponseBody
    public Result error(ArithmeticException e){
        System.out.println("特定执行");
        e.printStackTrace();
        return Result.fail().message("执行了特定异常");
    }


    //自定义异常处理
    @ExceptionHandler(ZhsException.class)
    @ResponseBody
    public Result error(ZhsException e){
        e.printStackTrace();
        return Result.fail().code(e.getCode()).message(e.getMessage());
    }



}
