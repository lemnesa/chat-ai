package com.gec.zhs.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

/**
 * @author zhs
 * @version 1.0
 * @date 2025-04-13
 * @description
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserDTO {
    private String username;

    private String password;
}
