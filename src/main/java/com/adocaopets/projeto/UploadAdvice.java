package com.adocaopets.projeto;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/** Volta ao formulário com um aviso quando a foto passa do tamanho permitido. */
@ControllerAdvice
public class UploadAdvice {

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String fotoGrande(HttpServletRequest request) {
        String rota = request.getRequestURI();
        if (!rota.matches("/pet/[0-9]+/editar")) {
            rota = "/pet";
        }
        return "redirect:" + rota + "?fotoGrande=true";
    }
}
