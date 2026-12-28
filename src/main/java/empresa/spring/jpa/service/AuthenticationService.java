package empresa.spring.jpa.service;

import empresa.spring.jpa.dto.RegisterRequestDto;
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
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final FuncionariosRepository funcionariosRepository;
    private final RolesRepository rolesRepository;
    private final PasswordEncoder passwordEncoder;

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





    public void validarEmail(String email){
        if (funcionariosRepository.existsByEmail(email)) {
            throw new BadRequestExceptionHandler("Email ja existente");
        }
    }

}
