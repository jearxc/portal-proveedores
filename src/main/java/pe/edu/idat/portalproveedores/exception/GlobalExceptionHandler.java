package pe.edu.idat.portalproveedores.exception;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger logger =
            LoggerFactory.getLogger(
                    GlobalExceptionHandler.class
            );

    @ExceptionHandler(Exception.class)
    public Object errorGenerico(
            Exception ex,
            Model model){

        if (ex instanceof ErrorResponse errorResponse) {
            return ResponseEntity
                    .status(errorResponse.getStatusCode())
                    .build();
        }

        logger.error(
                "Error no controlado: {}",
                ex.getMessage(),
                ex
        );

        model.addAttribute(
                "error",
                "Ocurrió un error inesperado. Intente nuevamente."
        );

        return "error-500";
    }

    @ExceptionHandler(UsuarioDuplicadoException.class)
    public String usuarioDuplicado(
            UsuarioDuplicadoException ex,
            Model model){

        model.addAttribute(
                "error",
                ex.getMessage()
        );

        return "error-negocio";
    }

    @ExceptionHandler(CorreoDuplicadoException.class)
    public String correoDuplicado(
            CorreoDuplicadoException ex,
            Model model){

        model.addAttribute(
                "error",
                ex.getMessage()
        );

        return "error-negocio";
    }

    @ExceptionHandler(RucDuplicadoException.class)
    public String rucDuplicado(
            RucDuplicadoException ex,
            Model model){

        model.addAttribute(
                "error",
                ex.getMessage()
        );

        return "error-negocio";
    }
}