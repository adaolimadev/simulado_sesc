package com.adaolimadev.sesc.controller;

import com.adaolimadev.sesc.dto.InscricaoDTO;
import com.adaolimadev.sesc.entity.Inscricao;
import com.adaolimadev.sesc.service.InscricaoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/inscricoes")
public class InscricaoController {
    private final InscricaoService service;


    public InscricaoController(InscricaoService s){
        this.service = s;
    }

    @PostMapping("/participante/{idParticipante}/atividade/{idAtividade}")
    public ResponseEntity<InscricaoDTO> criar(@PathVariable Long idParticipante, @PathVariable Long idAtividade) {

        InscricaoDTO novaInscricao = service.criar(idParticipante, idAtividade);

        return ResponseEntity.ok(novaInscricao);
    }

    @PutMapping("/participante/{idParticipante}/atividade/{idAtividade}/cancelar")
    public ResponseEntity<Void> cancelar(@PathVariable Long idParticipante, @PathVariable Long idAtividade) {

        service.cancelar(idParticipante, idAtividade);

        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<InscricaoDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }


    @GetMapping("/{id}")
    public ResponseEntity<InscricaoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }
}
