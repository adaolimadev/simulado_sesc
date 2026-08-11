package com.adaolimadev.sesc.service;

import com.adaolimadev.sesc.entity.Atividade;
import com.adaolimadev.sesc.entity.Inscricao;
import com.adaolimadev.sesc.entity.Participante;
import com.adaolimadev.sesc.enums.Situacao;
import com.adaolimadev.sesc.enums.SituacaoInscricao;
import com.adaolimadev.sesc.repository.AtividadeRepository;
import com.adaolimadev.sesc.repository.InscricaoRepository;
import com.adaolimadev.sesc.repository.ParticipanteRepository;
import org.springframework.stereotype.Service;


import java.time.LocalDateTime;
import java.util.List;

@Service
public class InscricaoService {

    private final InscricaoRepository repository;
    private final AtividadeRepository atividadeRepository;
    private final ParticipanteRepository participanteRepository;

    public InscricaoService(InscricaoRepository r, AtividadeRepository ar, ParticipanteRepository pr){
        this.repository = r;
        this.atividadeRepository = ar;
        this.participanteRepository = pr;
    }

    public Inscricao criar (Long idParticipante, Long idAtividade){

        Participante p = participanteRepository.findById(idParticipante).orElseThrow(
                () -> new RuntimeException("Participante não encontrado!")
        );

        Atividade a = atividadeRepository.findById(idAtividade).orElseThrow(
                () -> new RuntimeException("Atividade não encontrada!")
        );

        validarInscricao(a,p,idAtividade,idParticipante);

        Inscricao i = new Inscricao();

        i.setAtividade(a);
        i.setParticipante(p);
        i.setDataHoraInscricao(LocalDateTime.now());
        i.setSituacao(SituacaoInscricao.ATIVA);

        return repository.save(i);
    }

    public List<Inscricao> listar (){

        return repository.findAll();
    }

    public Inscricao buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(
                        () -> new RuntimeException("Inscrição não encontrada!")
                );
    }


    public void cancelar (Long idParticipante, Long idAtividade){

        Inscricao i = repository.findByParticipanteIdParticipanteAndAtividadeIdAtividadeAndSituacao(idParticipante,idAtividade,SituacaoInscricao.ATIVA)
                .orElseThrow(
                        ()-> new RuntimeException("Inscricao ativa não encontrada!")
                );
        i.setSituacao(SituacaoInscricao.CANCELADA);

        repository.save(i);
    }

    private void validarInscricao( Atividade a,Participante p,Long idAtividade, Long idParticipante) {


        if(p.getSituacao() != Situacao.ATIVA){
            throw new RuntimeException("Participante está Inativo!");
        }

        if(a.getSituacao() != Situacao.ATIVA){
            throw new RuntimeException("Atividade está Inativa!");
        }

        if(repository.existsByParticipanteIdParticipanteAndAtividadeIdAtividadeAndSituacao(idParticipante, idAtividade, SituacaoInscricao.ATIVA)){
            throw new RuntimeException("Participante já possui uma inscrição ativa nesta atividade!");
        }

        long inscricoesAtivas = repository.countByAtividadeIdAtividadeAndSituacao(idAtividade, SituacaoInscricao.ATIVA);

        if(inscricoesAtivas >= a.getQuantidadeVagas()){
            throw new RuntimeException("Não há vagas disponíveis para esta atividade");
        }
    }
}
