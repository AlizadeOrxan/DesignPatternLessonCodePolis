package DesignPatterns.singleton;

public class HokumetMain {
    public static void main(String[] args) {


        Hokumet h1 = Hokumet.getInstance();
        System.out.println(System.identityHashCode(h1));
        Hokumet h2 = Hokumet.getInstance();
        System.out.println(System.identityHashCode(h2));


        h1.showInfo();
        h2.showInfo();


        System.out.println(h1 == h2);
        System.out.println(h1.equals(h2));



    }
}
