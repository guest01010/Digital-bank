package org.example.bankprojet.Reposetories;


import org.example.bankprojet.Entities.Utilisateur;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.CrudRepository;

public interface UtilisateurRepository extends JpaRepository<Utilisateur, String> {
    public Utilisateur findByUsername(String username);
}