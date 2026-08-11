package com.adaolimadev.sesc.entity;

import com.adaolimadev.sesc.enums.SituacaoInscricao;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "inscricoes")
public class Inscricao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idInscricao;

    //Atividade 1 ---- N Inscricao
    @ManyToOne
    @JoinColumn(name = "id_atividade", nullable = false)
    private Atividade atividade;

    //Participante 1 ---- N Inscricao
    @ManyToOne
    @JoinColumn(name = "id_participante", nullable = false)
    private Participante participante;

    private LocalDateTime dataHoraInscricao;


    @Enumerated(EnumType.STRING)
    private SituacaoInscricao situacao;

    public Inscricao(){

    }

    public Long getIdInscricao() {
        return idInscricao;
    }

    public void setIdInscricao(Long idInscricao) {
        this.idInscricao = idInscricao;
    }

    public Atividade getAtividade() {
        return atividade;
    }

    public void setAtividade(Atividade atividade) {
        this.atividade = atividade;
    }

    public Participante getParticipante() {
        return participante;
    }

    public void setParticipante(Participante participante) {
        this.participante = participante;
    }

    public LocalDateTime getDataHoraInscricao() {
        return dataHoraInscricao;
    }

    public void setDataHoraInscricao(LocalDateTime dataHoraInscricao) {
        this.dataHoraInscricao = dataHoraInscricao;
    }

    public SituacaoInscricao getSituacao() {
        return situacao;
    }

    public void setSituacao(SituacaoInscricao situacao) {
        this.situacao = situacao;
    }
}
