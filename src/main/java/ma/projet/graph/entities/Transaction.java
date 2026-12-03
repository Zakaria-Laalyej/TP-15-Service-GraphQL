package ma.projet.graph.entities;


import jakarta.persistence.*;
import lombok.*;
import java.util.Date;

@Entity
@Table(name = "transactions")   // "transaction" est un mot réservé en SQL
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double montant;

    private Date date;   // même type que dateCreation dans Compte

    @Enumerated(EnumType.STRING)
    private TypeTransaction type;

    @ManyToOne
    private Compte compte;
}