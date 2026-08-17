package com.adaolimadev.sesc.service;
//O que deveria acontecer se tentarmos inativar uma atividade que possui inscrições ativas?
//R: Acredito que deva dar uma mensagem dizendo que existem inscricoes ativas, entao fluxo correto é cancelar as inscricoes antes de inativar a atividade

import com.adaolimadev.sesc.dto.AtividadeDTO;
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

    public AtividadeDTO criar (AtividadeDTO dto){

        validarAtividade(dto);

        Atividade novaAtividade = dto.toEntity();
        novaAtividade.setSituacao(Situacao.ATIVA);
        Atividade atividadeSalva = repository.save(novaAtividade);

        return  AtividadeDTO.fromEntity(atividadeSalva);
    }

    public List<AtividadeDTO> listar (){

        return repository.findAll()
                .stream()
                .map(AtividadeDTO::fromEntity)
                .toList();
    }

    public AtividadeDTO buscarPorId(Long id){
        Atividade atividade = repository.findById(id)
                .orElseThrow(
                        ()->new RuntimeException("Atividade não encontrada")
                );
        return  AtividadeDTO.fromEntity(atividade);
    }

    public AtividadeDTO atualizar (AtividadeDTO dto, Long id){
        Atividade atividade = repository.findById(id).orElseThrow(()->new RuntimeException("Atividade não encontrada"));

        validarAtividade(dto);

        atividade.setNome(dto.getNome());
        atividade.setDescricao(dto.getDescricao());
        atividade.setQuantidadeVagas(dto.getQuantidadeVagas());
        atividade.setDataHoraInicio(dto.getDataHoraInicio());
        atividade.setDataHoraFinal(dto.getDataHoraFinal());

        Atividade atividadeSalva = repository.save(atividade);

        return AtividadeDTO.fromEntity(atividadeSalva);
    }

    public void inativar(Long id){

        Atividade atividade = repository.findById(id).orElseThrow(()->new RuntimeException("Atividade não encontrada"));

        long quantidadeInscricoes = inscricaoRepository.countByAtividadeIdAtividadeAndSituacao(id, SituacaoInscricao.ATIVA);

        if(quantidadeInscricoes >0 ){
            throw new RuntimeException("Não é possível inativar a atividade enquanto houver inscrições ativas.");
        }


        atividade.setSituacao(Situacao.INATIVA);
        repository.save(atividade);
    }

    private void validarAtividade(AtividadeDTO a ){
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
