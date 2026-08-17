package com.adaolimadev.sesc.controller;

import com.adaolimadev.sesc.dto.ParticipanteDTO;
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
    public ResponseEntity<ParticipanteDTO> criar( @RequestBody ParticipanteDTO dto){
        return ResponseEntity.ok(service.criar(dto));
    }

    @GetMapping
   public ResponseEntity<List<ParticipanteDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ParticipanteDTO> buscarPorId(@PathVariable Long id){
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ParticipanteDTO> atualizar(@PathVariable Long id, @RequestBody ParticipanteDTO dto){
        return ResponseEntity.ok(service.atualizar(dto, id));
    }

    @PatchMapping("/{id}/inativar")
    public ResponseEntity<Void> inativar(@PathVariable Long id){
        service.inativar(id);

        return ResponseEntity.noContent().build();
    }


}
