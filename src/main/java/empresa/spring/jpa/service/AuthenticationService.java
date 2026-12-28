package empresa.spring.jpa.service;

import empresa.spring.jpa.config.TokenProvider;
import empresa.spring.jpa.dto.LoginRequestDto;
import empresa.spring.jpa.dto.RegisterRequestDto;
import empresa.spring.jpa.dto.TokenResponseDto;
import empresa.spring.jpa.dto.funcionariosDto.FuncionariosRequestDto;
import empresa.spring.jpa.dto.funcionariosDto.FuncionariosResponseDto;
import empresa.spring.jpa.entity.Roles.RolesEntity;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.entity.funcionarios.FuncionarioEntity;
import empresa.spring.jpa.enums.RolesTypeEnums;
import empresa.spring.jpa.exception.BadRequestExceptionHandler;
import empresa.spring.jpa.exception.ResouceExceptionHandler;
import empresa.spring.jpa.repository.FuncionariosRepository;
import empresa.spring.jpa.repository.RolesRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final FuncionariosRepository funcionariosRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;
    @Value("${jwt.expiration}")
    private Long expirationTime;

    @Transactional
    public void resgister(RegisterRequestDto dtoRegister) {
        validarEmail(dtoRegister.getEmail());

        RolesEntity role = rolesRepository.findByNome(RolesTypeEnums.FUNCIONARIO.name())
                .orElseGet(() -> rolesRepository.save(RolesEntity.builder()
                        .nome(RolesTypeEnums.FUNCIONARIO.name())
                        .build()));

        funcionariosRepository.save(FuncionarioEntity.builder()
                .nome(dtoRegister.getNome())
                .email(dtoRegister.getEmail())
                .roles(Set.of(role))
                .senha(passwordEncoder.encode(dtoRegister.getSenha()))
                .build());


    }

    public TokenResponseDto login(LoginRequestDto loginRequestDto){
        try {
            Authentication authenticate = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(
                    loginRequestDto.getEmail(), loginRequestDto.getSenha()));
            String token = tokenProvider.gerarToken(authenticate);
            return new TokenResponseDto(token, expirationTime);
        }catch (BadCredentialsException e){
            throw new BadRequestExceptionHandler("Credenciais inválidas");
        }catch (Exception e){
            throw e;
        }
    }



    public void validarEmail(String email){
        if (funcionariosRepository.existsByEmail(email)) {
            throw new BadRequestExceptionHandler("Email ja existente");
        }
    }

}
