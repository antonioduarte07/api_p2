package application.matricula;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import application.aluno.Aluno;
import application.curso.Curso;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    public List<Matricula> findByAluno(Aluno aluno);
    public List<Matricula> findByCurso(Curso curso);
    public Optional<Matricula> findByAlunoAndCurso(Aluno aluno, Curso curso);
}

