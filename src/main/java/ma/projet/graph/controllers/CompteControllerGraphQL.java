package ma.projet.graph.controllers;

import lombok.AllArgsConstructor;
import ma.projet.graph.dto.TransactionRequest;
import ma.projet.graph.entities.Compte;
import ma.projet.graph.entities.Transaction;
import ma.projet.graph.entities.TypeTransaction;
import ma.projet.graph.repositories.CompteRepositories;
import ma.projet.graph.repositories.TransactionRepositories;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import ma.projet.graph.dto.CompteRequest;
import java.text.ParseException;
import java.text.SimpleDateFormat;

import java.util.List;
import java.util.Map;

@Controller
@AllArgsConstructor
public class CompteControllerGraphQL {
    private CompteRepositories CompteRepositories;

    @QueryMapping
    public List<Compte> allComptes(){
        return CompteRepositories.findAll();
    }

    @QueryMapping
    public Compte compteById(@Argument Long id){
        Compte compte = CompteRepositories.findById(id).orElse(null);
        if(compte == null) throw new RuntimeException(String.format("Compte %s not found", id));
        else return compte;
    }

    @MutationMapping
    public Compte saveCompte(@Argument CompteRequest compte) throws ParseException {
        Compte c = new Compte();
        c.setSolde(compte.getSolde());
        c.setType(compte.getType());
        c.setDateCreation(new SimpleDateFormat("yyyy-MM-dd").parse(compte.getDateCreation()));
        return CompteRepositories.save(c);
    }

    @QueryMapping
    public Map<String, Object> totalSolde() {
        long count = CompteRepositories.count();
        double sum = CompteRepositories.sumSoldes();
        double average = count > 0 ? sum / count : 0;

        return Map.of(
                "count", count,
                "sum", sum,
                "average", average
        );
    }
    private CompteRepositories compteRepositories;
    private TransactionRepositories transactionRepository;   // injecté par @AllArgsConstructor

    @MutationMapping
    public Transaction addTransaction(@Argument("transaction") TransactionRequest request) throws ParseException {
        Compte compte = compteRepositories.findById(request.getCompteId())
                .orElseThrow(() -> new RuntimeException("Compte not found"));

        Transaction t = new Transaction();
        t.setMontant(request.getMontant());
        t.setType(request.getType());
        t.setDate(new SimpleDateFormat("yyyy-MM-dd").parse(request.getDate().replace("/", "-")));
        t.setCompte(compte);
        return transactionRepository.save(t);
    }

    @QueryMapping
    public List<Transaction> compteTransactions(@Argument Long id) {
        Compte compte = compteRepositories.findById(id)
                .orElseThrow(() -> new RuntimeException("Compte not found"));
        return transactionRepository.findByCompte(compte);
    }

    @QueryMapping
    public List<Transaction> allTransactions() {
        return transactionRepository.findAll();
    }
    @QueryMapping
    public double soldeCalcule(@Argument Long id) {
        return transactionRepository.soldeFromTransactions(id);
    }

    @QueryMapping
    public Map<String, Object> transactionStats() {
        return Map.of(
                "count", transactionRepository.count(),
                "sumDepots", transactionRepository.sumByType(TypeTransaction.DEPOT),
                "sumRetraits", transactionRepository.sumByType(TypeTransaction.RETRAIT)
        );
    }
}