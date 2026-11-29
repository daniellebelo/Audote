package com.adocaopets.projeto;

import com.adocaopets.projeto.Models.FotoService;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/** Mostra as fotos recém-enviadas e liga a verificação de login. */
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
        // Lê da pasta do código para a foto nova aparecer sem reiniciar o site
        registry.addResourceHandler("/img/pets/**")
                .addResourceLocations(pasta, "classpath:/static/img/pets/");
    }
}
