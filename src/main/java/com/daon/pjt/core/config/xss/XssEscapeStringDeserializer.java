package com.daon.pjt.core.config.xss;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JsonDeserializer;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.deser.ContextualDeserializer;
import org.springframework.web.util.HtmlUtils;

import java.io.IOException;

public class XssEscapeStringDeserializer extends JsonDeserializer<String> implements ContextualDeserializer {

	private final boolean escape;

	public XssEscapeStringDeserializer() {
		this(true);
	}

	public XssEscapeStringDeserializer(boolean escape) {
		this.escape = escape;
	}

	@Override
	public String deserialize(JsonParser p, DeserializationContext ctxt) throws IOException {
		String value = p.getText();
		return escape ? HtmlUtils.htmlEscape(value) : value;
	}

	@Override
	public JsonDeserializer<?> createContextual(DeserializationContext ctxt, BeanProperty property) throws JsonMappingException {
		if(property != null) {
			XssExclude annotation = property.getAnnotation(XssExclude.class);
			boolean escape = (annotation == null);
			return new XssEscapeStringDeserializer(escape);
		}

		return this;
	}

}
