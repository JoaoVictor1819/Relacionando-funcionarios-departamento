package empresa.spring.jpa.controller;

import empresa.spring.jpa.dto.departamentoDto.DepartamentoRequestDto;
import empresa.spring.jpa.dto.departamentoDto.DepartamentoResponseDto;
import empresa.spring.jpa.entity.departamento.DepartamentoEntity;
import empresa.spring.jpa.service.DepartamentoSevice;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/empresa/departamentos")
@RequiredArgsConstructor
@Tag(name = "Gerenciador de departamentto")
public class DepartamentoController {

    private final DepartamentoSevice departamentoSevice;


    @PostMapping
    @Operation(summary = "Criar Departamento", description = "Metodo responsavel pela criacao dos departamentos")
    public ResponseEntity<DepartamentoResponseDto> saveDepartamento(@Valid  @RequestBody DepartamentoRequestDto dto){
        DepartamentoResponseDto departamentoResponseDto = departamentoSevice.saveDepartamento(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(departamentoResponseDto);
    }

    @GetMapping
    @Operation(summary = "Listar Departamentos", description = "Metodo responsavel por listar todos os departamentos")
    public ResponseEntity<List<DepartamentoResponseDto>> findAllDepartamentos(){
        List<DepartamentoResponseDto> departamentoResponseDtos = departamentoSevice.findAllDepartamento();
        return ResponseEntity.status(HttpStatus.OK).body(departamentoResponseDtos);

    }

    @GetMapping("/search/name")
    @Operation(summary = "Buscar Departamento por nome", description = "Metodo responsavel por buscar departamento pelo nome")
    public ResponseEntity<List<DepartamentoResponseDto>> findByName(@RequestParam (required = false) String name){
        List<DepartamentoResponseDto> departamento = departamentoSevice.findByNameDepartamento(name);
        return ResponseEntity.status(HttpStatus.OK).body(departamento);
    }

    @GetMapping("/search/id")
    @Operation(summary = "Buscar Departamento por id", description = "Metodo responsavel por buscar departamento pelo id")
    public ResponseEntity<DepartamentoResponseDto> findById(@PathVariable Long id){
        DepartamentoResponseDto departamento = departamentoSevice.findByIdDepartamento(id);
        return ResponseEntity.status(HttpStatus.OK).body(departamento);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Deletar Departamento", description = "Metodo responsavel por deletar departamento pelo id")
    public void deleteDepartamento(@PathVariable Long id) {
        departamentoSevice.delete(id);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar Departamento", description = "Metodo responsavel por atualizar departamento pelo id")
    public ResponseEntity<DepartamentoResponseDto> updateDepartamento(@Valid @PathVariable Long id, @RequestBody DepartamentoRequestDto dto){
        DepartamentoResponseDto departamentoResponseDto = departamentoSevice.UpdateDepartamento(id, dto);
        return ResponseEntity.status(HttpStatus.OK).body(departamentoResponseDto);
    }
}
