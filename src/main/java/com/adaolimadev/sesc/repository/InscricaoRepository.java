package com.adaolimadev.sesc.repository;

import com.adaolimadev.sesc.entity.Inscricao;
import com.adaolimadev.sesc.enums.SituacaoInscricao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface InscricaoRepository extends JpaRepository <Inscricao, Long> {

    // Para verificar se o participante ja esta inscrito em uma atividade conforme situacao
    boolean existsByParticipanteIdParticipanteAndAtividadeIdAtividadeAndSituacao(Long participanteId, Long atividadeId, SituacaoInscricao situacao);

    //Para verificar quantas inscricoes ativas tem uma atividade
    long countByAtividadeIdAtividadeAndSituacao(Long atividadeId, SituacaoInscricao situacao);

    //Para verificar quantas inscricoes ativas tem um participante
    long countByParticipanteIdParticipanteAndSituacao(Long participanteId, SituacaoInscricao situacao);


    Optional<Inscricao> findByParticipanteIdParticipanteAndAtividadeIdAtividadeAndSituacao(
            Long participanteId,
            Long atividadeId,
            SituacaoInscricao situacao
    );

}
