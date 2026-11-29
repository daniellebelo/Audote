package com.adocaopets.projeto;

import com.adocaopets.projeto.Models.FotoService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Libera as fotos da pasta "uploads" e liga a verificação de login. */
@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(new LoginInterceptor());
    }

    @Override
    public void addResourceHandlers(ResourceHandlerRegistry registry) {
        String pasta = FotoService.PASTA.toAbsolutePath().toUri().toString();
        if (!pasta.endsWith("/")) {
            pasta += "/";
        }
        registry.addResourceHandler("/uploads/**").addResourceLocations(pasta);
    }
}
