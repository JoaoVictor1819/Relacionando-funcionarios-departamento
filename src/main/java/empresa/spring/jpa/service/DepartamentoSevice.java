package empresa.spring.jpa.service;

import empresa.spring.jpa.dto.departamentoDto.DepartamentoRequestDto;
import empresa.spring.jpa.dto.departamentoDto.DepartamentoResponseDto;
import empresa.spring.jpa.dto.funcionariosDto.FuncionariosResponseDto;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.exception.BadRequestExceptionHandler;
import empresa.spring.jpa.exception.ResouceExceptionHandler;
import empresa.spring.jpa.repository.DepartamentoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartamentoSevice {

    private final DepartamentoRepository departamentoRepository;

    public DepartamentoResponseDto saveDepartamento(DepartamentoRequestDto dtoDepartamento) {

        validarNomeDepartamento(dtoDepartamento.getNome());

        DepartamentoEntity departamentoEntity = DepartamentoEntity.builder()
                .nome(dtoDepartamento.getNome())
                .salarioFixo(dtoDepartamento.getSalarioFixo())
                .descricao(dtoDepartamento.getDescricao())
                .build();

        DepartamentoEntity departamentoSave = departamentoRepository.save(departamentoEntity);
        return toResponse(departamentoSave);
    }


    public void validarNomeDepartamento(String nome){
        if (departamentoRepository.existsByNome(nome)){
            throw new BadRequestExceptionHandler("Departamento ja existe");
        }
    }

    public List<DepartamentoResponseDto> findAllDepartamento(){
        List<DepartamentoEntity> departamento = departamentoRepository.findAll();

        return departamento.stream()
                .map(this::toResponse)
                .toList();
    }

    private DepartamentoResponseDto toResponse(DepartamentoEntity departamentoEntity){
      List<FuncionariosResponseDto> funcionariosResponseDtos = departamentoEntity.getFuncionarios().stream()
              .map(f -> new FuncionariosResponseDto(f.getId(),f.getDataCriacaoFuncionario(),f.getNome(),f.getIdade(),f.getEmail(),f.getDepartamento().getId(),f.getDepartamento().getNome(),f.getEndereco()))
              .toList();

       return new DepartamentoResponseDto(departamentoEntity.getId(),
               departamentoEntity.getNome(),
               departamentoEntity.getSalarioFixo(),
               departamentoEntity.getDescricao(),
               funcionariosResponseDtos);
    }

    public List<DepartamentoResponseDto> findByNameDepartamento(String name){
        List<DepartamentoEntity> departamentoNome = departamentoRepository.findByNomeContainingIgnoreCase(name);

        if (departamentoNome == null){
            departamentoRepository.findAll();
        }

        assert departamentoNome != null;
        return departamentoNome.stream()
                .map(this::toResponse)
                .toList();
    }

    public DepartamentoResponseDto findByIdDepartamento(Long id){
        DepartamentoEntity departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new BadRequestExceptionHandler("Departamento não encontrado"));

        List<FuncionariosResponseDto> funcionariosResponseDto = departamento.getFuncionarios().stream()
                .map(f -> new FuncionariosResponseDto(f.getId(),f.getDataCriacaoFuncionario(),f.getNome(),f.getIdade(),f.getEmail(),f.getDepartamento().getId(), f.getDepartamento().getNome(), f.getEndereco()))
                .toList();

        return new DepartamentoResponseDto(departamento.getId(),
                departamento.getNome(),
                departamento.getSalarioFixo(),
                departamento.getDescricao(),
                funcionariosResponseDto);

    }

    @Transactional
    public void delete(Long id){
        DepartamentoEntity departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new BadRequestExceptionHandler("Departamento não encontrado"));

        if (!departamento.getFuncionarios().isEmpty()){
            throw new RuntimeException("Não é possível excluir o departamento, pois existem funcionários associados a ele.");
        }

        departamentoRepository.delete(departamento);
    }

    @Transactional
    public DepartamentoResponseDto UpdateDepartamento(Long id, DepartamentoRequestDto dtoDepartamento){
        DepartamentoEntity departamento = departamentoRepository.findById(id)
                .orElseThrow(() -> new ResouceExceptionHandler("Este id nao faz parte de nenhum departamento existente"));

        departamento.setNome(dtoDepartamento.getNome());
        departamento.setSalarioFixo(dtoDepartamento.getSalarioFixo());
        departamento.setDescricao(dtoDepartamento.getDescricao());

        DepartamentoEntity departamentoUpdate = departamentoRepository.save(departamento);
        return toResponse(departamentoUpdate);
    }

}
