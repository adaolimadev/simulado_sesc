package com.adaolimadev.sesc.dto;


import com.adaolimadev.sesc.entity.Inscricao;
import com.adaolimadev.sesc.enums.SituacaoInscricao;
import java.time.LocalDateTime;

public class InscricaoDTO {

    private Long idInscricao;
    private Long idParticipante;
    private String nomeParticipante;
    private Long idAtividade;
    private String nomeAtividade;
    private LocalDateTime dataHoraInscricao;
    private SituacaoInscricao situacao;

    public InscricaoDTO (){

    }

    public Long getIdInscricao() {
        return idInscricao;
    }

    public void setIdInscricao(Long idInscricao) {
        this.idInscricao = idInscricao;
    }

    public Long getIdParticipante() {
        return idParticipante;
    }

    public void setIdParticipante(Long idParticipante) {
        this.idParticipante = idParticipante;
    }

    public String getNomeParticipante() {
        return nomeParticipante;
    }

    public void setNomeParticipante(String nomeParticipante) {
        this.nomeParticipante = nomeParticipante;
    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public String getNomeAtividade() {
        return nomeAtividade;
    }

    public void setNomeAtividade(String nomeAtividade) {
        this.nomeAtividade = nomeAtividade;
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

    public static InscricaoDTO fromEntity(Inscricao i){
        InscricaoDTO dto = new InscricaoDTO();

        dto.setIdInscricao(i.getIdInscricao());
        dto.setIdParticipante(i.getParticipante().getIdParticipante());
        dto.setNomeParticipante(i.getParticipante().getNome());
        dto.setIdAtividade(i.getAtividade().getIdAtividade());
        dto.setNomeAtividade(i.getAtividade().getNome());
        dto.setDataHoraInscricao(i.getDataHoraInscricao());
        dto.setSituacao(i.getSituacao());

        return dto;
    }

}
