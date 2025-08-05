package com.ssg.pjt.core.config.xss;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.module.SimpleModule;
import jakarta.annotation.PostConstruct;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.util.HtmlUtils;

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
