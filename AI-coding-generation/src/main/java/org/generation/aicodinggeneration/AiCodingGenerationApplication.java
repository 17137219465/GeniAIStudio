package org.generation.aicodinggeneration;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy(exposeProxy = true)
public class AiCodingGenerationApplication {

	public static void main(String[] args) {
		SpringApplication.run(AiCodingGenerationApplication.class, args);
	}

}
