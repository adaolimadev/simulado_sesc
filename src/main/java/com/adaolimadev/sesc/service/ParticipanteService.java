package com.adaolimadev.sesc.service;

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



    public Participante criar (Participante p) {

        validarCriarParticipante(p);
        p.setSituacao(Situacao.ATIVA);

        return repository.save(p);

    }

    public List<Participante>  listar (){
        return repository.findAll();
    }

    public Participante buscarPorId(Long id){
        return repository.findById(id).orElseThrow(
                ()-> new RuntimeException("Participante não encontrado!")
        );

    }



    public Participante atualizar(Participante p, Long id){
        Participante participante = buscarPorId(id);

        validarAtualizarParticipante(p, id);

        participante.setNome(p.getNome());
        participante.setEmail(p.getEmail());
        participante.setCpf(p.getCpf());
        participante.setTelefone(p.getTelefone());
        participante.setDataNascimento(p.getDataNascimento());



        return repository.save(participante);

    }

    public void inativar (Long id){
        //Participante p = repository.findById(id).orElseThrow(()-> new RuntimeException("Participante não encontrado!"));
        Participante p = buscarPorId(id);

        validarInativarParticipante(id);

        p.setSituacao(Situacao.INATIVA);
        repository.save(p);

    }

    private void validarAtualizarParticipante(Participante p, Long id) {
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


    private void validarCriarParticipante(Participante p){
        if(repository.existsByCpf(p.getCpf())){
            throw new RuntimeException("Cpf já cadastrado!");
        }

        if(repository.existsByEmail(p.getEmail())){
            throw new RuntimeException("Email já cadastrado!");
        }
    }


}
