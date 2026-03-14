package com.lzq.tilaswebbackend.vo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class LoginVo {
    private Integer id;
    private String username;
    private String name;
    private String token;
}

