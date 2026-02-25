package DesignPatterns.adapter;

public class AdapterMain {
    public static void main(String[] args) {

        KohneVilka k = new KohneVilka();
        Vilka v = new Rozetka(k);


        v.chargeEtme();


    }
}
