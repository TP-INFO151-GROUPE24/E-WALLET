package com.groupe24.contoler;
import com.groupe24.model.TauxChange;
import com.groupe24.service.TauxChangeService;
import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class AdminController {

    private final TauxChangeService tauxChangeService;
    private final TransactionService transactionService;

    public AdminController(TauxChangeService tauxChangeService,
                           TransactionService transactionService) {

        if (tauxChangeService == null || transactionService == null) {
            throw new IllegalArgumentException(
                    "Les services sont obligatoires.");
        }

        this.tauxChangeService = tauxChangeService;
        this.transactionService = transactionService;
    }

    public TauxChange ajouterTaux(String deviseSource,
                                  String deviseCible,
                                  BigDecimal taux) {

        return tauxChangeService.ajouterTaux(
                deviseSource, deviseCible, taux);
    }

    public void modifierTaux(long idTaux, BigDecimal nouveauTaux) {
        tauxChangeService.modifierTaux(idTaux, nouveauTaux);
    }

    public void desactiverTaux(long idTaux) {
        tauxChangeService.desactiverTaux(idTaux);
    }

    public void activerTaux(long idTaux) {
        tauxChangeService.activerTaux(idTaux);
    }

    public List<TauxChange> consulterTaux() {
        return tauxChangeService.afficherTousLesTaux();
    }

    public List<Transaction> consulterTransactions() {
        return transactionService.consulterHistorique();
    }

    public Map<Transaction.Type, Long> rapportParType() {

        return transactionService.consulterHistorique()
                .stream()
                .collect(Collectors.groupingBy(
                        Transaction::getType,
                        Collectors.counting()));
    }

    public Map<Transaction.Statut, Long> rapportParStatut() {

        return transactionService.consulterHistorique()
                .stream()
                .collect(Collectors.groupingBy(
                        Transaction::getStatut,
                        Collectors.counting()));
    }

    public BigDecimal totalMontants() {

        return transactionService.consulterHistorique()
                .stream()
                .filter(t -> t.getStatut()
                        == Transaction.Statut.REUSSIE)
                .map(Transaction::getMontant)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal totalFrais() {

        return transactionService.consulterHistorique()
                .stream()
                .filter(t -> t.getStatut()
                        == Transaction.Statut.REUSSIE)
                .map(t -> t.getFraisPourcentage()
                        .add(t.getFraisFixes()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal totalTaxes() {

        return transactionService.consulterHistorique()
                .stream()
                .filter(t -> t.getStatut()
                        == Transaction.Statut.REUSSIE)
                .map(Transaction::getTaxe)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public String genererRapport() {

        List<Transaction> transactions =
                transactionService.consulterHistorique();

        long total = transactions.size();

        long reussies = transactions.stream()
                .filter(t -> t.getStatut()
                        == Transaction.Statut.REUSSIE)
                .count();

        long rejetees = transactions.stream()
                .filter(t -> t.getStatut()
                        == Transaction.Statut.REJETEE)
                .count();

        return "========== RAPPORT ADMINISTRATIF ==========\n"
                + "Nombre total : " + total + "\n"
                + "Transactions réussies : " + reussies + "\n"
                + "Transactions rejetées : " + rejetees + "\n"
                + "Montants des opérations : " + totalMontants() + "\n"
                + "Frais collectés : " + totalFrais() + "\n"
                + "Taxes collectées : " + totalTaxes() + "\n"
                + "===========================================";
    }
}