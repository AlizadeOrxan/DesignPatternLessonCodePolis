package DesignPatterns.singleton;

public class Hokumet {

    private static Hokumet instance;

    private Hokumet(){
        System.out.println("Hokumet yaradildi");
    }


    public static Hokumet getInstance(){
        if (instance == null){
            instance = new Hokumet();
        }

        return instance;
    }

    void showInfo(){
        System.out.println("Nazirler kabineti quruldu");
    }
}
