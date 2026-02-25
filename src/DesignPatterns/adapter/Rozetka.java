package DesignPatterns.adapter;

public class Rozetka implements Vilka {

    private KohneVilka kohneVilka;

    public Rozetka(KohneVilka kohneVilka) {
        this.kohneVilka = kohneVilka;
    }

    @Override
    public void chargeEtme() {
        kohneVilka.chargeEtme();
    }
}
