package ma.projet.graph;

import ma.projet.graph.entities.Compte;
import ma.projet.graph.entities.TypeCompte;
import ma.projet.graph.repositories.CompteRepositories;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;

@SpringBootApplication
public class GraphQLApplication {

    public static void main(String[] args) {
        SpringApplication.run(GraphQLApplication.class, args);
    }

    @Bean
    CommandLineRunner start(CompteRepositories compteRepositories) {
        return args -> {
            Compte c1 = new Compte();
            c1.setSolde(5000);
            c1.setType(TypeCompte.COURANT);
            c1.setDateCreation(new Date());
            compteRepositories.save(c1);

            Compte c2 = new Compte();
            c2.setSolde(8000);
            c2.setType(TypeCompte.EPARGNE);
            c2.setDateCreation(new Date());
            compteRepositories.save(c2);
        };
    }
}
