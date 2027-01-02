package com.groupe24.service;
import com.groupe24.model.TauxChange;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TauxChangeService {

    private final List<TauxChange> listeTaux;
    private long prochainId;

    public TauxChangeService() {
        this.listeTaux = new ArrayList<>();
        this.prochainId = 1;
    }

    public TauxChange ajouterTaux(String deviseSource,
                                  String deviseCible,
                                  BigDecimal taux) {

        verifierDevises(deviseSource, deviseCible);

        if (taux == null || taux.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Le taux doit être supérieur à zéro.");
        }

        if (rechercherTaux(deviseSource, deviseCible) != null) {
            throw new IllegalArgumentException(
                    "Ce taux existe déjà.");
        }

        TauxChange nouveauTaux = new TauxChange(
                prochainId++,
                deviseSource,
                deviseCible,
                taux);

        listeTaux.add(nouveauTaux);

        return nouveauTaux;
    }

    public void modifierTaux(long idTaux, BigDecimal nouveauTaux) {

        TauxChange taux = trouverTauxParId(idTaux);
        taux.setTaux(nouveauTaux);
    }

    public TauxChange rechercherTaux(String source, String cible) {

        if (source == null || cible == null) {
            return null;
        }

        for (TauxChange taux : listeTaux) {
            if (taux.isActif()
                    && taux.getDeviseSource().equalsIgnoreCase(source)
                    && taux.getDeviseCible().equalsIgnoreCase(cible)) {
                return taux;
            }
        }

        return null;
    }

    public BigDecimal convertir(BigDecimal montant,
                                String deviseSource,
                                String deviseCible) {

        if (montant == null || montant.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException(
                    "Montant invalide.");
        }

        if (deviseSource == null || deviseCible == null
                || deviseSource.isBlank() || deviseCible.isBlank()) {
            throw new IllegalArgumentException(
                    "Les devises sont obligatoires.");
        }

        if (deviseSource.equalsIgnoreCase(deviseCible)) {
            return montant.setScale(2, RoundingMode.HALF_UP);
        }

        TauxChange taux = rechercherTaux(
                deviseSource, deviseCible);

        if (taux == null) {
            // Recherche du taux inverse.
            TauxChange tauxInverse = rechercherTaux(
                    deviseCible, deviseSource);

            if (tauxInverse == null) {
                throw new IllegalArgumentException(
                        "Aucun taux de conversion disponible.");
            }

            return montant.divide(
                    tauxInverse.getTaux(),
                    2,
                    RoundingMode.HALF_UP);
        }

        return montant.multiply(taux.getTaux())
                .setScale(2, RoundingMode.HALF_UP);
    }

    public TauxChange trouverTauxParId(long idTaux) {

        for (TauxChange taux : listeTaux) {
            if (taux.getIdTaux() == idTaux) {
                return taux;
            }
        }

        throw new IllegalArgumentException(
                "Taux de change introuvable.");
    }

    public void desactiverTaux(long idTaux) {
        trouverTauxParId(idTaux).setActif(false);
    }

    public void activerTaux(long idTaux) {
        trouverTauxParId(idTaux).setActif(true);
    }

    public List<TauxChange> afficherTousLesTaux() {
        return Collections.unmodifiableList(listeTaux);
    }

    private void verifierDevises(String source, String cible) {

        if (source == null || cible == null
                || source.isBlank() || cible.isBlank()) {
            throw new IllegalArgumentException(
                    "Les devises sont obligatoires.");
        }

        if (source.equalsIgnoreCase(cible)) {
            throw new IllegalArgumentException(
                    "Les devises doivent être différentes.");
        }
    }
}