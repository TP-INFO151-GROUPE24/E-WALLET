package com.groupe24.repository;

import com.groupe24.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;


    public interface UsersRepository extends JpaRepository<Users,Long> {

        boolean existsByEmail(String email);

        boolean existsByNumero(String numero);
    }

