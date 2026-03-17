package com.lzq.tilaswebbackend.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@Getter
@Setter
@AllArgsConstructor
public class NameValueVo {
    private String name;
    private Integer value;
}

