package application.aluno;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class AlunoService {
    @Autowired
    private AlunoRepository alunoRepo;

    public Iterable<AlunoDTO> getAll() {
        return alunoRepo.findAll().stream().map(AlunoDTO::new).toList();
    }

    public AlunoDTO insert(AlunoInsertDTO dados) {
        // Verificar se o email já existe
        Optional<Aluno> alunoExistente = alunoRepo.findByEmail(dados.email());
        if(alunoExistente.isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Email já cadastrado"
            );
        }
        
        return new AlunoDTO(alunoRepo.save(new Aluno(dados)));
    }

    public AlunoDTO getOne(Long id) {
        Optional<Aluno> resultado = alunoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        return new AlunoDTO(resultado.get());
    }

    public AlunoDTO update(Long id, AlunoInsertDTO dadosAluno) {
        Optional<Aluno> resultado = alunoRepo.findById(id);

        if(resultado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }

        // Verificar se o email já existe em outro aluno
        Optional<Aluno> alunoComEmail = alunoRepo.findByEmail(dadosAluno.email());
        if(alunoComEmail.isPresent() && !alunoComEmail.get().getId().equals(id)) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "Email já cadastrado para outro aluno"
            );
        }

        resultado.get().setNome(dadosAluno.nome());
        resultado.get().setEmail(dadosAluno.email());
        resultado.get().setTelefone(dadosAluno.telefone());
        if(dadosAluno.dataMatricula() != null) {
            resultado.get().setDataMatricula(dadosAluno.dataMatricula());
        }

        return new AlunoDTO(alunoRepo.save(resultado.get()));
    }

    public void delete(Long id) {
        if(!alunoRepo.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Aluno não encontrado"
            );
        }
        alunoRepo.deleteById(id);
    }
}

