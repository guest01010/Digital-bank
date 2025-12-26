package com.estn.gestsclients.service;

import com.estn.gestsclients.entities.AppRole;
import com.estn.gestsclients.entities.Utilisateur;

public interface CompteUtilisateurService {
    Utilisateur addNewUser(String username, String password,String email, String confirmPassword);
    AppRole addNewRole(String role);
    void addRoleToUser(String username, String role);
    void removeRoleFromUser(String username, String role);
    Utilisateur loadUserByUsername(String username);

}
