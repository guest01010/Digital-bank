package com.estn.gestsclients.service;

import com.estn.gestsclients.entities.AppRole;
import com.estn.gestsclients.entities.Utilisateur;
import com.estn.gestsclients.repositories.AppRoleRepository;
import com.estn.gestsclients.repositories.UtilisateurRepository;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Service
@Transactional
@AllArgsConstructor
public class CompteUtilisateurServiceImpl implements CompteUtilisateurService {

    private final UtilisateurRepository userRepository;

    private  final AppRoleRepository roleRepository;

    private  final PasswordEncoder passwordEncoder;



    @Override
    public Utilisateur addNewUser(String username, String password, String email, String confirmPassword) {
        Utilisateur user = userRepository.findByUsername(username);
        if(user != null) {
            throw new RuntimeException("User already exists");
        }
        if(!password.equals(confirmPassword)) {
            throw new RuntimeException("Passwords do not match");
        }
        user = user.builder()
                .idUtilisateur(UUID.randomUUID().toString())
                .username(username)
                .password(passwordEncoder.encode(password))
                .email(email)
                .build();

        return userRepository.save(user);
    }

    @Override
    public AppRole addNewRole(String roleName) {
        AppRole appRole = roleRepository.findById(roleName).orElse(null);
        if(appRole != null) {
            throw new RuntimeException("Role already exists");
        }
        appRole = AppRole.builder().role(roleName).build();

        return roleRepository.save(appRole);
    }

    @Override
    public void addRoleToUser(String username, String role) {
        Utilisateur user = userRepository.findByUsername(username);
        AppRole appRole = roleRepository.findById(role).get();
        user.getRoles().add(appRole);
    }

    @Override
    public void removeRoleFromUser(String username, String role) {
        Utilisateur user = userRepository.findByUsername(username);
        AppRole appRole = roleRepository.findById(role).get();
        user.getRoles().remove(appRole);
    }

    @Override
    public Utilisateur loadUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
}
