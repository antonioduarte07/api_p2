package application.matricula;

import java.time.LocalDate;

import application.aluno.AlunoDTO;
import application.curso.CursoDTO;

public record MatriculaDTO(
    Long id,
    LocalDate dataMatricula,
    String status,
    AlunoDTO aluno,
    CursoDTO curso
) {
    public MatriculaDTO(Matricula matricula) {
        this(
            matricula.getId(),
            matricula.getDataMatricula(),
            matricula.getStatus(),
            new AlunoDTO(matricula.getAluno()),
            new CursoDTO(matricula.getCurso())
        );
    }
}

