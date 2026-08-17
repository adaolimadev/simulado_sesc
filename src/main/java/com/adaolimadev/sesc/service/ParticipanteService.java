package com.adaolimadev.sesc.service;

import com.adaolimadev.sesc.dto.ParticipanteDTO;
import com.adaolimadev.sesc.entity.Participante;
import com.adaolimadev.sesc.enums.Situacao;
import com.adaolimadev.sesc.enums.SituacaoInscricao;
import com.adaolimadev.sesc.repository.InscricaoRepository;
import com.adaolimadev.sesc.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipanteService {

    private final ParticipanteRepository repository;
    private final InscricaoRepository inscricaoRepository;

    public ParticipanteService(ParticipanteRepository repository, InscricaoRepository inscricaoRepository){

        this.repository = repository;
        this.inscricaoRepository = inscricaoRepository;

    }



    public ParticipanteDTO criar(ParticipanteDTO dto){

        validarCriarParticipante(dto);
        Participante participante = dto.toEntity();
        participante.setSituacao(Situacao.ATIVA);
        Participante participanteSalvo = repository.save(participante);
        return ParticipanteDTO.fromEntity(participanteSalvo);

    }

    public List<ParticipanteDTO> listar() {

        return repository.findAll()
                .stream()
                .map(ParticipanteDTO::fromEntity)
                .toList();
    }

   public ParticipanteDTO buscarPorId(Long id){
        Participante participante = repository.findById(id)
                .orElseThrow(
                        ()-> new RuntimeException("Participante não encontrado!")
                );
        return ParticipanteDTO.fromEntity(participante);
   }



    public ParticipanteDTO atualizar(ParticipanteDTO dto, Long id){

        Participante participante = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Participante não encontrado!")
                );

        validarAtualizarParticipante(dto, id);

        participante.setNome(dto.getNome());
        participante.setEmail(dto.getEmail());
        participante.setCpf(dto.getCpf());
        participante.setTelefone(dto.getTelefone());
        participante.setDataNascimento(dto.getDataNascimento());


        Participante participanteSalvo = repository.save(participante);
        return ParticipanteDTO.fromEntity(participanteSalvo);

    }

    public void inativar (Long id){
        //Participante p = repository.findById(id).orElseThrow(()-> new RuntimeException("Participante não encontrado!"));
        Participante p = repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Participante não encontrado!")
                );

        validarInativarParticipante(id);

        p.setSituacao(Situacao.INATIVA);
        repository.save(p);

    }

    private void validarAtualizarParticipante(ParticipanteDTO p, Long id) {
        //Fazer validacao do cpf e email se ele ja existir no banco de dados
        if(repository.existsByCpfAndIdParticipanteNot(p.getCpf(), id)){
            throw new RuntimeException("Cpf já cadastrado!");
        }

        if(repository.existsByEmailAndIdParticipanteNot(p.getEmail(), id)){
            throw new RuntimeException("Email já cadastrado!");
        }
    }

    private void validarInativarParticipante(Long id) {

        long quantidadeInscricoesAtivas =
                inscricaoRepository.countByParticipanteIdParticipanteAndSituacao(
                        id,
                        SituacaoInscricao.ATIVA
                );

        if (quantidadeInscricoesAtivas > 0) {
            throw new RuntimeException(
                    "Não é possível inativar o participante enquanto houver inscrições ativas."
            );
        }
    }


    private void validarCriarParticipante(ParticipanteDTO p){
        if(repository.existsByCpf(p.getCpf())){
            throw new RuntimeException("Cpf já cadastrado!");
        }

        if(repository.existsByEmail(p.getEmail())){
            throw new RuntimeException("Email já cadastrado!");
        }
    }


}
