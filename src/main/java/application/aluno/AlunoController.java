package application.aluno;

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
@RequestMapping("/alunos")
@Tag(name = "Alunos", description = "API para gerenciamento de alunos")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    @PostMapping
    @Operation(summary = "Cadastra um novo aluno",
        description = "Cria um novo aluno no sistema com os dados fornecidos.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aluno cadastrado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos ou email já cadastrado")
    })
    public AlunoDTO insert(@RequestBody AlunoInsertDTO novoAluno) {
        return alunoService.insert(novoAluno);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um aluno por ID",
        description = "Retorna os dados de um aluno específico identificado pelo ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aluno encontrado"),
        @ApiResponse(responseCode = "404", description = "Aluno não encontrado")
    })
    public AlunoDTO getOne(
        @Parameter(description = "ID do aluno a ser buscado")
        @PathVariable Long id) {
        return alunoService.getOne(id);
    }

    @GetMapping
    @Operation(summary = "Lista todos os alunos",
        description = "Retorna uma lista com todos os alunos cadastrados no sistema.")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public Iterable<AlunoDTO> getAll() {
        return alunoService.getAll();
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza um aluno existente",
        description = "Altera os dados de um aluno já cadastrado, identificado pelo ID.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Aluno atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Aluno não encontrado"),
        @ApiResponse(responseCode = "400", description = "Email já cadastrado para outro aluno")
    })
    public AlunoDTO update(
        @Parameter(description = "ID do aluno a ser atualizado")
        @PathVariable Long id, 
        @RequestBody AlunoInsertDTO novosDados) {
        return alunoService.update(id, novosDados);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remove um aluno",
        description = "Exclui permanentemente um aluno com base no ID informado.")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Aluno removido com sucesso"),
        @ApiResponse(responseCode = "404", description = "Aluno não encontrado")
    })
    public void remove(
        @Parameter(description = "ID do aluno a ser removido")
        @PathVariable Long id) {
        alunoService.delete(id);
    }
}

