package empresa.spring.jpa.service;

import empresa.spring.jpa.dto.funcionariosDto.FuncionariosRequestDto;
import empresa.spring.jpa.dto.funcionariosDto.FuncionariosResponseDto;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.entity.funcionarios.FuncionarioEntity;
import empresa.spring.jpa.exception.ResouceExceptionHandler;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    @Transactional
    public FuncionariosResponseDto resgister(FuncionariosRequestDto dtoFuncionario) {
        DepartamentoEntity departamento = departamentoRepository.findById(dtoFuncionario.getIdDepartamento())
                .orElseThrow(() -> new ResouceExceptionHandler("Departamento não encontrado"));

        validarEmail(dtoFuncionario.getEmail());

        FuncionarioEntity funcionarioEntity = FuncionarioEntity.builder()
                .nome(dtoFuncionario.getNome())
                .idade(dtoFuncionario.getIdade())
                .email(dtoFuncionario.getEmail())
                .senha(dtoFuncionario.getSenha())
                .departamento(departamento)
                .build();

        FuncionarioEntity funcionarioResponse = funcionariosRepository.save(funcionarioEntity);
        return toResponse(funcionarioResponse);
    }

}
