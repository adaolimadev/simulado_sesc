package com.adaolimadev.sesc.dto;

import com.adaolimadev.sesc.entity.Atividade;
import com.adaolimadev.sesc.enums.Situacao;
import java.time.LocalDateTime;

public class AtividadeDTO {

    private Long idAtividade;
    private String nome;
    private String descricao;
    private LocalDateTime dataHoraInicio;
    private LocalDateTime dataHoraFinal;
    private Integer quantidadeVagas;
    private Situacao situacao;

    public AtividadeDTO(){

    }

    public Long getIdAtividade() {
        return idAtividade;
    }

    public void setIdAtividade(Long idAtividade) {
        this.idAtividade = idAtividade;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataHoraInicio() {
        return dataHoraInicio;
    }

    public void setDataHoraInicio(LocalDateTime dataHoraInicio) {
        this.dataHoraInicio = dataHoraInicio;
    }

    public LocalDateTime getDataHoraFinal() {
        return dataHoraFinal;
    }

    public void setDataHoraFinal(LocalDateTime dataHoraFinal) {
        this.dataHoraFinal = dataHoraFinal;
    }

    public Integer getQuantidadeVagas() {
        return quantidadeVagas;
    }

    public void setQuantidadeVagas(Integer quantidadeVagas) {
        this.quantidadeVagas = quantidadeVagas;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public static AtividadeDTO fromEntity (Atividade a){
        AtividadeDTO dto = new AtividadeDTO();

        dto.setIdAtividade(a.getIdAtividade());
        dto.setNome(a.getNome());
        dto.setDescricao(a.getDescricao());
        dto.setDataHoraInicio(a.getDataHoraInicio());
        dto.setDataHoraFinal(a.getDataHoraFinal());
        dto.setQuantidadeVagas(a.getQuantidadeVagas());
        dto.setSituacao(a.getSituacao());

        return dto;
    }

    public Atividade toEntity(){
        Atividade a = new Atividade();

        a.setNome(this.nome);
        a.setDescricao(this.descricao);
        a.setDataHoraInicio(this.dataHoraInicio);
        a.setDataHoraFinal(this.getDataHoraFinal());
        a.setQuantidadeVagas(this.quantidadeVagas);

        return a;

    }
}
