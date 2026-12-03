package ma.projet.graph.dto;

import lombok.Data;
import ma.projet.graph.entities.TypeCompte;

@Data
public class CompteRequest {
    private double solde;
    private String dateCreation;
    private TypeCompte type;
}