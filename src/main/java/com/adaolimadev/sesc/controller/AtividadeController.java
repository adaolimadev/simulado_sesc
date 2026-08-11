package com.adaolimadev.sesc.controller;

import com.adaolimadev.sesc.entity.Atividade;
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
    public ResponseEntity <Atividade> criar (@RequestBody Atividade a){
        Atividade novaAtividade = service.criar(a);
        return ResponseEntity.ok(novaAtividade);
    }

    @GetMapping
    public ResponseEntity <List<Atividade>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity <Atividade> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Atividade> atualizar(@PathVariable Long id, @RequestBody Atividade a){
        return ResponseEntity.ok(service.atualizar(a, id));
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id){
        service.inativar(id);

        return ResponseEntity.noContent().build();
    }


}
