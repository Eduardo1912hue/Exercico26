package org.example.exercico26.controller;

import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.example.exercico26.dto.DesenvolvedoraResposeDTO;
import org.example.exercico26.model.Desenvolvedora;
import org.example.exercico26.service.DesenvolvedoraService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/desenvolvedora")
public class DesenvolvedoraController {

    @Autowired
    private  DesenvolvedoraService service;
    @Operation(summary = "Listar Desenvolvedora")
    @GetMapping
    public List<DesenvolvedoraResposeDTO> listar() {
        return service.listar();
    }

    @PostMapping
    public DesenvolvedoraResposeDTO salvar(@RequestBody @Valid DesenvolvedoraResposeDTO dto) {
        return service.salvar(dto);
    }

    @GetMapping("/{IdDesenvolvedora}")

    public DesenvolvedoraResposeDTO buscarPorId(@PathVariable Long IdDesenvolvedora) throws Exception {
        return service.buscarPorId(IdDesenvolvedora);
    }
    @DeleteMapping("/{IdDesenvolvedora}")
    public void deletar(@PathVariable Long IdDesenvovedora) throws Exception {
        service.deletar(IdDesenvovedora);
    }
}



