package com.gec.zhs.exception;

import com.gec.zhs.utils.ResultCodeEnum;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-06-03
 * @description
 */
@Data
public class ZhsException extends RuntimeException{

    private Integer code;

    private String message;

    private ResultCodeEnum resultCode;

    public ZhsException(Throwable e){
        super(e);
    }

    public ZhsException(String message){
        super(message);
        this.message = message;
    }

    public ZhsException(String message,Throwable e){
        super(message,e);
        this.message = message;
    }

    public ZhsException(ResultCodeEnum resultCode){
        super(resultCode.getMessage());
        this.resultCode = resultCode;
        this.code = resultCode.getCode();
        this.message = resultCode.getMessage();
    }

    public ZhsException(Integer code,String message){
        super(message);
        this.code = code;
        this.message = message;
    }

}
