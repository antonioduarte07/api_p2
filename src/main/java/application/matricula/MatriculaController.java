package application.matricula;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/matriculas")
@Tag(name = "Matrículas", description = "API para gerenciamento de matrículas de alunos em cursos")
public class MatriculaController {
    @Autowired
    private MatriculaService matriculaService;

    @PostMapping
    @Operation(summary = "Registra uma nova matrícula",
        description = "Cria uma nova matrícula relacionando um aluno a um curso.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Matrícula registrada com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou aluno já matriculado no curso"),
        @ApiResponse(responseCode = "404", description = "Aluno ou curso não encontrado")
    })
    public MatriculaDTO insert(@RequestBody MatriculaInsertDTO novaMatricula) {
        return matriculaService.insert(novaMatricula);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca uma matrícula por ID",
        description = "Retorna os dados de uma matrícula específica identificada pelo ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Matrícula encontrada"),
        @ApiResponse(responseCode = "404", description = "Matrícula não encontrada")
    })
    public MatriculaDTO getOne(
        @Parameter(description = "ID da matrícula a ser buscada")
        @PathVariable Long id) {
        return matriculaService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Lista todas as matrículas",
        description = "Retorna uma lista com todas as matrículas registradas no sistema.")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public Iterable<MatriculaDTO> getAll() {
        return matriculaService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza uma matrícula existente",
        description = "Altera os dados de uma matrícula já registrada, identificada pelo ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Matrícula atualizada com sucesso"),
        @ApiResponse(responseCode = "404", description = "Matrícula, aluno ou curso não encontrado"),
        @ApiResponse(responseCode = "400", description = "Aluno já matriculado no curso")
    })
    public MatriculaDTO update(
        @Parameter(description = "ID da matrícula a ser atualizada")
        @PathVariable Long id, 
        @RequestBody MatriculaInsertDTO novosDados) {
        return matriculaService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove uma matrícula",
        description = "Exclui permanentemente uma matrícula com base no ID informado.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Matrícula removida com sucesso"),
        @ApiResponse(responseCode = "404", description = "Matrícula não encontrada")
    })
    public void remove(
        @Parameter(description = "ID da matrícula a ser removida")
        @PathVariable Long id) {
        matriculaService.delete(id);
    }
}

