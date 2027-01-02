package com.groupe24.service;

import com.groupe24.model.Users;
import com.groupe24.repository.UsersRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;


@Service



public class UsersService {
    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder encodeur = new BCryptPasswordEncoder();
    public UsersService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }
    public Users inscrire(Users user) {
        if (usersRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email deja utilise");
        }
        
        if (usersRepository.existsByNumero(user.getNumero())) {
            throw new IllegalArgumentException( "Numero deja utilise");
        }
            String motDePasseChiffre = encodeur.encode(user.getMotDePasse());
            user.setMotDePasse(motDePasseChiffre);
            return usersRepository.save(user);
        }
    
}
