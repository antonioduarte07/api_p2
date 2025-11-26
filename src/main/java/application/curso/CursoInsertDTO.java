package application.curso;

public record CursoInsertDTO(
    String nome,
    String descricao,
    Integer cargaHoraria,
    String status
) {
}

