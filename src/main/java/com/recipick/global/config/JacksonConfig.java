package com.recipick.global.config;

import java.time.OffsetDateTime;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tools.jackson.core.JacksonException;
import tools.jackson.core.JsonGenerator;
import tools.jackson.databind.SerializationContext;
import tools.jackson.databind.module.SimpleModule;
import tools.jackson.databind.ser.std.StdScalarSerializer;

@Configuration
public class JacksonConfig {

    @Bean
    public SimpleModule utcDateTimeModule(){
        SimpleModule module = new SimpleModule("recipick-utc-date-time");

        module.addSerializer(
                OffsetDateTime.class, new StdScalarSerializer<OffsetDateTime>(OffsetDateTime.class) {
                    @Override
                    public void serialize(OffsetDateTime value, JsonGenerator generator,
                            SerializationContext context) {
                        generator.writeString(value.toInstant().toString());
                    }
                }
        );
        return module;
    }

}
