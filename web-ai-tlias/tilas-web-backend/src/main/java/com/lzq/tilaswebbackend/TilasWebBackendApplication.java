package com.lzq.tilaswebbackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.mybatis.spring.annotation.MapperScan;

@SpringBootApplication
@MapperScan("com.lzq.tilaswebbackend.mapper")
public class TilasWebBackendApplication {

	public static void main(String[] args) {
		SpringApplication.run(TilasWebBackendApplication.class, args);
	}

}
