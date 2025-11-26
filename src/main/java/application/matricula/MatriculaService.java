package application.matricula;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import application.aluno.Aluno;
import application.aluno.AlunoRepository;
import application.curso.Curso;
import application.curso.CursoRepository;

@Service
public class MatriculaService {
    @Autowired
    private MatriculaRepository matriculaRepo;
    
    @Autowired
    private AlunoRepository alunoRepo;
    
    @Autowired
    private CursoRepository cursoRepo;

    public Iterable<MatriculaDTO> getAll() {
        return matriculaRepo.findAll().stream().map(MatriculaDTO::new).toList();
    }

    public MatriculaDTO insert(MatriculaInsertDTO dados) {
        // Verificar se aluno existe
        Optional<Aluno> aluno = alunoRepo.findById(dados.alunoId());
        if(aluno.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        // Verificar se curso existe
        Optional<Curso> curso = cursoRepo.findById(dados.cursoId());
        if(curso.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Curso não encontrado"
            );
        }

        // Verificar se já existe matrícula para este aluno e curso
        Optional<Matricula> matriculaExistente = matriculaRepo.findByAlunoAndCurso(aluno.get(), curso.get());
        if(matriculaExistente.isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Aluno já está matriculado neste curso"
            );
        }

        return new MatriculaDTO(matriculaRepo.save(new Matricula(dados, aluno.get(), curso.get())));
    }

    public MatriculaDTO getOne(Long id) {
        Optional<Matricula> resultado = matriculaRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Matrícula não encontrada"
            );
        }

        return new MatriculaDTO(resultado.get());
    }

    public MatriculaDTO update(Long id, MatriculaInsertDTO dadosMatricula) {
        Optional<Matricula> resultado = matriculaRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Matrícula não encontrada"
            );
        }

        // Verificar se aluno existe
        Optional<Aluno> aluno = alunoRepo.findById(dadosMatricula.alunoId());
        if(aluno.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        // Verificar se curso existe
        Optional<Curso> curso = cursoRepo.findById(dadosMatricula.cursoId());
        if(curso.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Curso não encontrado"
            );
        }

        // Verificar se já existe outra matrícula para este aluno e curso
        Optional<Matricula> matriculaExistente = matriculaRepo.findByAlunoAndCurso(aluno.get(), curso.get());
        if(matriculaExistente.isPresent() && !matriculaExistente.get().getId().equals(id)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Aluno já está matriculado neste curso"
            );
        }

        resultado.get().setAluno(aluno.get());
        resultado.get().setCurso(curso.get());
        resultado.get().setStatus(dadosMatricula.status());
        if(dadosMatricula.dataMatricula() != null) {
            resultado.get().setDataMatricula(dadosMatricula.dataMatricula());
        }

        return new MatriculaDTO(matriculaRepo.save(resultado.get()));
    }

    public void delete(Long id) {
        if(!matriculaRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Matrícula não encontrada"
            );
        }
        matriculaRepo.deleteById(id);
    }
}

