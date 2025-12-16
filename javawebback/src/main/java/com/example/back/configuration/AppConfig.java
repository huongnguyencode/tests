package com.example.back.configuration;

import io.github.cdimascio.dotenv.Dotenv;
import jakarta.annotation.PostConstruct;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @PostConstruct
    public void loadEnv() {

        Dotenv dotenv = Dotenv.configure()
                .ignoreIfMissing()   // ⭐ QUAN TRỌNG NHẤT
                .load();

        setIfPresent("GOOGLE_CLIENT_ID", dotenv);
        setIfPresent("GOOGLE_CLIENT_SECRET", dotenv);
        setIfPresent("OPENAI_API_KEY", dotenv);
        setIfPresent("QDRANT_URL", dotenv);
        setIfPresent("QDRANT_API_KEY", dotenv);
    }

    private void setIfPresent(String key, Dotenv dotenv) {
        String value = dotenv.get(key);
        if (value != null && !value.isEmpty()) {
            System.setProperty(key, value);
        }
    }
}
