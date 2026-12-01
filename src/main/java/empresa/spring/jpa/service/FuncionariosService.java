package empresa.spring.jpa.service;

import empresa.spring.jpa.dto.funcionariosDto.FuncionariosRequestDto;
import empresa.spring.jpa.dto.funcionariosDto.FuncionariosResponseDto;
import empresa.spring.jpa.entity.FuncionarioResumoProjection;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.entity.funcionarios.FuncionarioEntity;
import empresa.spring.jpa.exception.BadRequestExceptionHandler;
import empresa.spring.jpa.exception.ResouceExceptionHandler;
import empresa.spring.jpa.repository.DepartamentoRepository;
import empresa.spring.jpa.repository.FuncionariosRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FuncionariosService {

    private final FuncionariosRepository funcionariosRepository;
    private final DepartamentoRepository departamentoRepository;

    @Transactional
    public FuncionariosResponseDto saveFuncionario(FuncionariosRequestDto dtoFuncionario) {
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


    public void validarEmail(String email){
        if (funcionariosRepository.existsByEmail(email)) {
            throw new BadRequestExceptionHandler("Email ja existente");
        }
    }

    public List<FuncionariosResponseDto> findAllFuncionarios(){
        List<FuncionarioEntity> funcionarios = funcionariosRepository.findAll();


        return funcionarios.stream()
                .map(this::toResponse)
                .toList();
    }

    private FuncionariosResponseDto toResponse(FuncionarioEntity f){
        return new FuncionariosResponseDto(f.getId(), f.getDataCriacaoFuncionario(), f.getNome(), f.getIdade(),f.getEmail(), f.getDepartamento().getId(), f.getDepartamento().getNome(), f.getEndereco());
    }


    public Page<FuncionarioResumoProjection> findAllFuncionariosPage(Integer page, Integer size) {
        return funcionariosRepository.getAllFuncionarioPage(PageRequest.of(page, size));
    }

    public List<FuncionariosResponseDto> listFuncionariosName(String name){
        List<FuncionarioEntity> funcionarioEntities = funcionariosRepository.findByNomeContainingIgnoreCase(name);

        if (funcionarioEntities == null){
            throw new ResouceExceptionHandler("Nao existe nenhum funcionario cadastrado");
        }
        return funcionarioEntities.stream()
                .map(this::toResponse)
                .toList();
    }

    public FuncionariosResponseDto findByIdFuncionarios(Long id){
        FuncionarioEntity funcionario = funcionariosRepository.findById(id)
                .orElseThrow(() -> new ResouceExceptionHandler("Funcionario nao encontrado"));

        return toResponse(funcionario);
    }


    @Transactional
    public void deleteFuncionarios(Long id){
        funcionariosRepository.deleteById(id);
    }

    @Transactional
    public FuncionariosResponseDto updateFuncionario(Long id, FuncionariosRequestDto dtoFuncionario) {
        FuncionarioEntity funcionario = funcionariosRepository.findById(id)
                .orElseThrow(() -> new BadRequestExceptionHandler("Este id de funcionario nao existe"));

        DepartamentoEntity departamento = departamentoRepository.findById(dtoFuncionario.getIdDepartamento())
                        .orElseThrow(() -> new BadRequestExceptionHandler("Este departemento nao existe"));

        funcionario.setNome(dtoFuncionario.getNome());
        funcionario.setEmail(dtoFuncionario.getEmail());
        funcionario.setSenha(dtoFuncionario.getSenha());
        funcionario.setDepartamento(departamento);

        FuncionarioEntity funcionarioUpdate = funcionariosRepository.save(funcionario);
        return toResponse(funcionarioUpdate);

    }
}
