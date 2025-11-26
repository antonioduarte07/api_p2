package application.curso;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CursoService {
    @Autowired
    private CursoRepository cursoRepo;

    public Iterable<CursoDTO> getAll() {
        return cursoRepo.findAll().stream().map(CursoDTO::new).toList();
    }

    public CursoDTO insert(CursoInsertDTO dados) {
        return new CursoDTO(cursoRepo.save(new Curso(dados)));
    }

    public CursoDTO getOne(Long id) {
        Optional<Curso> resultado = cursoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Curso não encontrado"
            );
        }

        return new CursoDTO(resultado.get());
    }

    public CursoDTO update(Long id, CursoInsertDTO dadosCurso) {
        Optional<Curso> resultado = cursoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Curso não encontrado"
            );
        }

        resultado.get().setNome(dadosCurso.nome());
        resultado.get().setDescricao(dadosCurso.descricao());
        resultado.get().setCargaHoraria(dadosCurso.cargaHoraria());
        resultado.get().setStatus(dadosCurso.status());

        return new CursoDTO(cursoRepo.save(resultado.get()));
    }

    public void delete(Long id) {
        if(!cursoRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Curso não encontrado"
            );
        }
        cursoRepo.deleteById(id);
    }
}

