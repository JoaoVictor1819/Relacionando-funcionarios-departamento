package empresa.spring.jpa.handler;


import empresa.spring.jpa.exception.BadRequestExceptionHandler;
import empresa.spring.jpa.exception.ResouceExceptionHandler;
import empresa.spring.jpa.exception.RestErroMenssage;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class RestGlobalExceptionHandler{

    @ExceptionHandler(ResouceExceptionHandler.class)
    public ResponseEntity<RestErroMenssage> resouceExceptionHandler(ResouceExceptionHandler ex){
        RestErroMenssage restErroMenssage = RestErroMenssage.builder()
                .menssage(ex.getMessage())
                .status(HttpStatus.NOT_FOUND)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(restErroMenssage);
    }

    @ExceptionHandler(BadRequestExceptionHandler.class)
    public ResponseEntity<RestErroMenssage> badRequestExceptionHandler(BadRequestExceptionHandler ex){
        RestErroMenssage restErroMenssage = RestErroMenssage.builder()
                .menssage(ex.getMessage())
                .status(HttpStatus.BAD_REQUEST)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(restErroMenssage);
    }

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<RestErroMenssage> runtimeExceptionHandler(RuntimeException ex){
        RestErroMenssage restErroMenssage = RestErroMenssage.builder()
                .menssage(ex.getMessage())
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(restErroMenssage);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<RestErroMenssage> FormatIvalidExceptionHandler(HttpMessageNotReadableException ex){
        RestErroMenssage restErroMenssage = RestErroMenssage.builder()
                .menssage("Formato de data inválido!. Formato aceito: dd/MM/yyyy")
                .status(HttpStatus.BAD_REQUEST)
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(restErroMenssage);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> methodArgumentNotValid(MethodArgumentNotValidException ex){
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
            errors.put(error.getField(), error.getDefaultMessage())
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errors);
    }

}
