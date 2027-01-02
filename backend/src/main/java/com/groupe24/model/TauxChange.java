package com.groupe24.model;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TauxChange {

    private long idTaux;
    private String deviseSource;
    private String deviseCible;
    private BigDecimal taux;
    private LocalDateTime dateApplication;
    private boolean actif;

    public TauxChange() {
        this.dateApplication = LocalDateTime.now();
        this.actif = true;
    }

    public TauxChange(long idTaux,
                      String deviseSource,
                      String deviseCible,
                      BigDecimal taux) {

        this();

        this.idTaux = idTaux;
        this.deviseSource = deviseSource.toUpperCase();
        this.deviseCible = deviseCible.toUpperCase();
        setTaux(taux);
    }

    public long getIdTaux() {
        return idTaux;
    }

    public void setIdTaux(long idTaux) {
        this.idTaux = idTaux;
    }

    public String getDeviseSource() {
        return deviseSource;
    }

    public void setDeviseSource(String deviseSource) {
        this.deviseSource = deviseSource.toUpperCase();
    }

    public String getDeviseCible() {
        return deviseCible;
    }

    public void setDeviseCible(String deviseCible) {
        this.deviseCible = deviseCible.toUpperCase();
    }

    public BigDecimal getTaux() {
        return taux;
    }

    public void setTaux(BigDecimal taux) {
        if (taux == null || taux.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Le taux doit être supérieur à zéro.");
        }

        this.taux = taux;
        this.dateApplication = LocalDateTime.now();
    }

    public LocalDateTime getDateApplication() {
        return dateApplication;
    }

    public boolean isActif() {
        return actif;
    }

    public void setActif(boolean actif) {
        this.actif = actif;
    }

    @Override
    public String toString() {
        return "TauxChange{" +
                "idTaux=" + idTaux +
                ", deviseSource='" + deviseSource + '\'' +
                ", deviseCible='" + deviseCible + '\'' +
                ", taux=" + taux +
                ", dateApplication=" + dateApplication +
                ", actif=" + actif +
                '}';
    }
}
