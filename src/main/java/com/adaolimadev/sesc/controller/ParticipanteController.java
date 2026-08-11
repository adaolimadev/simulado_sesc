package com.adaolimadev.sesc.controller;

import com.adaolimadev.sesc.entity.Participante;
import com.adaolimadev.sesc.service.ParticipanteService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participantes")
public class ParticipanteController {
    private final ParticipanteService service;

    public ParticipanteController (ParticipanteService p){
        this.service = p;
    }

    @PostMapping
    public ResponseEntity<Participante> criar (@RequestBody Participante p){
        Participante novoParticipante = service.criar(p);
        return ResponseEntity.ok(novoParticipante);
    }

    @GetMapping
    public ResponseEntity <List<Participante>> listar(){
        return  ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Participante> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Participante> atualizar(@PathVariable Long id, @RequestBody Participante p){
        return ResponseEntity.ok(service.atualizar(p, id));
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id){
        service.inativar(id);

        return ResponseEntity.noContent().build();
    }


}
