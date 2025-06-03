package com.gec.zhs.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ZhsException extends RuntimeException{
    private Integer code;

    private String message;


}
