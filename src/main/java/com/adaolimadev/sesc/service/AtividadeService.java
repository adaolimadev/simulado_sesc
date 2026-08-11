package com.adaolimadev.sesc.service;
//O que deveria acontecer se tentarmos inativar uma atividade que possui inscrições ativas?
//R: Acredito que deva dar uma mensagem dizendo que existem inscricoes ativas, entao fluxo correto é cancelar as inscricoes antes de inativar a atividade

import com.adaolimadev.sesc.entity.Atividade;
import com.adaolimadev.sesc.enums.Situacao;
import com.adaolimadev.sesc.enums.SituacaoInscricao;
import com.adaolimadev.sesc.repository.AtividadeRepository;
import com.adaolimadev.sesc.repository.InscricaoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AtividadeService {

    private final AtividadeRepository repository;
    private final InscricaoRepository inscricaoRepository;


    public AtividadeService (AtividadeRepository r, InscricaoRepository ir){

        this.repository = r;
        this.inscricaoRepository = ir;
    }

    public Atividade  criar (Atividade a){

        validarAtividade(a);

        a.setSituacao(Situacao.ATIVA);

        return repository.save(a);
    }

    public List<Atividade> listar (){
        return repository.findAll();
    }

    public Atividade buscarPorId(Long id){
        return  repository.findById(id).orElseThrow(
                () -> new RuntimeException("Atividade não encontrada!")
        );
    }

    public Atividade atualizar (Atividade a, Long id){
        Atividade atividade = buscarPorId(id);

        validarAtividade(a);

        atividade.setNome(a.getNome());
        atividade.setDescricao(a.getDescricao());
        atividade.setQuantidadeVagas(a.getQuantidadeVagas());
        atividade.setDataHoraInicio(a.getDataHoraInicio());
        atividade.setDataHoraFinal(a.getDataHoraFinal());


        return repository.save(atividade);
    }

    public void inativar(Long id){

        Atividade a = buscarPorId(id);

        long quantidadeInscricoes = inscricaoRepository.countByAtividadeIdAtividadeAndSituacao(id, SituacaoInscricao.ATIVA);

        if(quantidadeInscricoes >0 ){
            throw new RuntimeException("Não é possível inativar a atividade enquanto houver inscrições ativas.");
        }


        a.setSituacao(Situacao.INATIVA);
        repository.save(a);
    }

    private void validarAtividade(Atividade a ){
        if (a.getQuantidadeVagas() == null || a.getQuantidadeVagas() <= 0) {
            throw new RuntimeException(
                    "A quantidade de vagas deve ser maior que zero!"
            );
        }

        if (a.getDataHoraInicio() == null || a.getDataHoraFinal() == null) {
            throw new RuntimeException(
                    "Data e hora de início e final são obrigatórias!"
            );
        }

        if (!a.getDataHoraFinal().isAfter(a.getDataHoraInicio())) {
            throw new RuntimeException(
                    "A data e hora final deve ser posterior à data e hora inicial!"
            );
        }
    }
}
