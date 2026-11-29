package com.adocaopets.projeto;

import com.adocaopets.projeto.Models.FotoService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Permite que o navegador acesse as fotos gravadas na pasta "uploads". */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String pasta = FotoService.PASTA.toAbsolutePath().toUri().toString();
        if (!pasta.endsWith("/")) {
            pasta += "/";
        }
        registry.addResourceHandler("/uploads/**").addResourceLocations(pasta);
    }
}
