package main.java.storefront.database;

import com.fasterxml.jackson.databind.ObjectMapper;

public final class JsonConfig {
	public static final ObjectMapper MAPPER = new ObjectMapper()
            .findAndRegisterModules();
}
