package ma.projet.graph.repositories;

import ma.projet.graph.entities.Compte;
import ma.projet.graph.entities.Transaction;
import ma.projet.graph.entities.TypeTransaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface TransactionRepositories extends JpaRepository<Transaction, Long> {

    List<Transaction> findByCompte(Compte compte);

    @Query("SELECT COALESCE(SUM(t.montant), 0) FROM Transaction t WHERE t.type = :type")
    double sumByType(@Param("type") TypeTransaction type);
    @Query("""
    SELECT COALESCE(SUM(CASE WHEN t.type = ma.projet.graph.entities.TypeTransaction.DEPOT
                             THEN t.montant ELSE -t.montant END), 0)
    FROM Transaction t WHERE t.compte.id = :compteId
    """)
    double soldeFromTransactions(@Param("compteId") Long compteId);
}