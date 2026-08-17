package com.adaolimadev.sesc.dto;

import com.adaolimadev.sesc.entity.Participante;
import com.adaolimadev.sesc.enums.Situacao;

import java.time.LocalDate;


public class ParticipanteDTO {

    private Long idParticipante;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private Situacao situacao;

    public ParticipanteDTO(){

    }

    public Long getIdParticipante() {
        return idParticipante;
    }

    public void setIdParticipante(Long idParticipante) {
        this.idParticipante = idParticipante;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public static ParticipanteDTO fromEntity(Participante p){
        ParticipanteDTO dto = new ParticipanteDTO();

        dto.setIdParticipante(p.getIdParticipante());
        dto.setNome(p.getNome());
        dto.setCpf(p.getCpf());
        dto.setEmail(p.getEmail());
        dto.setTelefone(p.getTelefone());
        dto.setDataNascimento(p.getDataNascimento());
        dto.setSituacao(p.getSituacao());

        return dto;
    }

    public Participante toEntity() {
        Participante p = new Participante();

        p.setNome(this.nome);
        p.setCpf(this.cpf);
        p.setEmail(this.email);
        p.setTelefone(this.telefone);
        p.setDataNascimento(this.dataNascimento);
        p.setSituacao(this.situacao);

        return p;
    }

}
