package com.adaolimadev.sesc.controller;

import com.adaolimadev.sesc.dto.AtividadeDTO;
import com.adaolimadev.sesc.service.AtividadeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/atividades")
public class AtividadeController {
    private final AtividadeService service;

    public AtividadeController (AtividadeService a){
        this.service = a;

    }

    @PostMapping
    public ResponseEntity <AtividadeDTO> criar (@RequestBody AtividadeDTO dto){
        return ResponseEntity.ok(service.criar(dto));
    }

    @GetMapping
    public ResponseEntity <List<AtividadeDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity <AtividadeDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<AtividadeDTO> atualizar(@PathVariable Long id, @RequestBody AtividadeDTO dto){
        return ResponseEntity.ok(service.atualizar(dto, id));
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id){
        service.inativar(id);

        return ResponseEntity.noContent().build();
    }


}
