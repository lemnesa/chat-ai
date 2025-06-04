package com.gec.zhs.entity.vo;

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
@NoArgsConstructor
@AllArgsConstructor
public class UserVO {
    private String userId;

    private String username;

    private String password;

    private String uuid;
}
