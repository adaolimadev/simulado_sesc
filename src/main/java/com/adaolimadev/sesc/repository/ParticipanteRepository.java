package com.adaolimadev.sesc.repository;

import com.adaolimadev.sesc.entity.Participante;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ParticipanteRepository  extends JpaRepository<Participante, Long> {

    boolean existsByCpf (String cpf);

    boolean existsByEmail (String email);

    boolean existsByCpfAndIdParticipanteNot(String cpf, Long Id);

    boolean existsByEmailAndIdParticipanteNot(String email, Long Id);

}
