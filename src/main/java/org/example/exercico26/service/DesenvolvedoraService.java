package org.example.exercico26.service;

import org.example.exercico26.dto.DesenvolvedoraResposeDTO;
import org.example.exercico26.model.Desenvolvedora;
import org.example.exercico26.repository.DesenvolvedoraRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DesenvolvedoraService {
    private final DesenvolvedoraRepository repository;

public DesenvolvedoraService(DesenvolvedoraRepository repository){
    this.repository = repository;
}

public DesenvolvedoraResposeDTO salvar(DesenvolvedoraResposeDTO dto){
    Desenvolvedora desenvolvedora = new Desenvolvedora();
    desenvolvedora.setNome(dto.nome());
    desenvolvedora.setPais(dto.pais());
    desenvolvedora.setAnoFundacao(dto.anoFundacao());

    Desenvolvedora salvo = repository.save(desenvolvedora);
    return toResponseDTO(salvo);

}
    private DesenvolvedoraResposeDTO toResponseDTO(Desenvolvedora desenvolvedora) {
        return new DesenvolvedoraResposeDTO(
                desenvolvedora.getIdDesenvolvedora(),
                desenvolvedora.getNome(),
                desenvolvedora.getPais(),
                desenvolvedora.getAnoFundacao()

        );
    }

    public List<DesenvolvedoraResposeDTO> listar(){
        return repository.findAll().stream().map(this::toResponseDTO).toList();
    }
public DesenvolvedoraResposeDTO  buscarPorId(Long IdDesenvolvedora) throws Exception {
    Desenvolvedora desenvolvedora = repository.findById( IdDesenvolvedora)
            .orElseThrow(() ->new Exception("Desenvolvedora não encontrada"));

    return toResponseDTO(desenvolvedora);
}
    public void deletar(Long IdDesenvolvedora) throws Exception {
        Desenvolvedora desenvolvedora = repository.findById(IdDesenvolvedora)
                .orElseThrow(() -> new Exception("Desenvolvedora não encontrada"));
        repository.delete(desenvolvedora);
    }
}




