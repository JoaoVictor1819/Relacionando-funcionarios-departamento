package empresa.spring.jpa.controller;


import empresa.spring.jpa.dto.LoginRequestDto;
import empresa.spring.jpa.dto.RegisterRequestDto;
import empresa.spring.jpa.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v1/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody @Valid RegisterRequestDto registerRequestDto)throws  Exception{
        authenticationService.register(registerRequestDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/Login")
    public void login(@RequestBody @Valid LoginRequestDto loginRequestDto)throws  Exception{
        authenticationService.login(loginRequestDto);
    }

}
