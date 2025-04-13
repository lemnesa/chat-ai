package com.gec.zhs.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ZhsException extends RuntimeException{
    private Integer code;

    private String message;
}
