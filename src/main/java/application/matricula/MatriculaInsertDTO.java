package application.matricula;

import java.time.LocalDate;

public record MatriculaInsertDTO(
    Long alunoId,
    Long cursoId,
    LocalDate dataMatricula,
    String status
) {
}

