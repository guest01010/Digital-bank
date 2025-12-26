package org.example.bankprojet.service;


import org.example.bankprojet.Entities.AppRole;
import org.example.bankprojet.Entities.Utilisateur;

public interface CompteUtilisateurService {
    Utilisateur addNewUser(String username, String password, String email, String confirmPassword);
    AppRole addNewRole(String role);
    void addRoleToUser(String username, String role);
    void removeRoleFromUser(String username, String role);
    Utilisateur loadUserByUsername(String username);

}
