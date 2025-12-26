package org.example.bankprojet;

import org.example.bankprojet.DTO.Cbdto;
import org.example.bankprojet.Entities.Client;
import org.example.bankprojet.Metier.IOperationsService;
import org.example.bankprojet.Metier.IcbService;
import org.example.bankprojet.Reposetories.IClientRepo;
import org.example.bankprojet.service.CompteUtilisateurService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class BankProjetApplication {
    @Bean
    CommandLineRunner initUsers(CompteUtilisateurService service) {
        return args -> {
            service.addNewRole("ADMIN");
            service.addNewUser("admin", "admin", "amin@gmail.com", "admin");
            service.addRoleToUser("admin", "ADMIN");
            service.addNewRole("USER");
            service.addNewUser("user", "user", "soulayman@gmail.com", "user");
            service.addRoleToUser("user", "USER");
        };
    }


    public static void main(String[] args) {
        SpringApplication.run(BankProjetApplication.class, args);
    }

    @Bean
    CommandLineRunner start(
            IClientRepo clientRepo,
            IcbService cbService,
            IOperationsService operationsService
    ) {
        return args -> {


            Client client1 = Client.builder()
                    .name("amin")
                    .email("amin@gmail.com")
                    .build();
            clientRepo.save(client1);

            Client client2 = Client.builder()
                    .name("soulayman")
                    .email("soulayman@gmail.com")
                    .build();
            clientRepo.save(client2);


            Cbdto cc1 = Cbdto.builder()
                    .id(client1.getId())
                    .sold(9000.0)
                    .decouvert(0.0)
                    .devise("MAD")
                    .build();
            cbService.ajouterCompteCourant(cc1);


            Cbdto ce1 = Cbdto.builder()
                    .id(client1.getId())
                    .sold(10000.0)
                    .tauxInteret(4.5)
                    .devise("MAD")
                    .build();
            cbService.ajouterCompteEpargne(ce1);


            Cbdto cc2 = Cbdto.builder()
                    .id(client2.getId())
                    .sold(91000.0)
                    .decouvert(0.0)
                    .devise("MAD")
                    .build();
            cbService.ajouterCompteCourant(cc2);

        };
    }
}
