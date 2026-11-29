package com.adocaopets.projeto;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

/** Volta ao cadastro com um aviso quando a foto passa do tamanho permitido. */
@ControllerAdvice
public class UploadAdvice {

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String fotoGrande() {
        return "redirect:/pet?fotoGrande=true";
    }
}
