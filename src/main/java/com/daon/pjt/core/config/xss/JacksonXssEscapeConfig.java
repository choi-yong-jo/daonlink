package com.daon.pjt.core.config.xss;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class JacksonXssEscapeConfig  {

	private final ObjectMapper objectMapper;

	public JacksonXssEscapeConfig(ObjectMapper objectMapper) {
		this.objectMapper = objectMapper;
	}

	@PostConstruct
	public void setUp() {
		SimpleModule module = new SimpleModule();
		module.addDeserializer(String.class, new XssEscapeStringDeserializer());
		objectMapper.registerModule(module);
	}

}
