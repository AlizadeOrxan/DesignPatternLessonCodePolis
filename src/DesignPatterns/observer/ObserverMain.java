package DesignPatterns.observer;

public class ObserverMain {
    public static void main(String[] args) {


        Channel ch =  new Channel();

        User u1 = new User("Namiq");
        User u2 = new User("Ilham");

        ch.subscribe(u1);
        ch.subscribe(u2);

        ch.sendAll("Derse 5 dq sonra fasile verilecek");

        ch.unsubscribe(u2);

        ch.sendAll("Yeni mesaj");




    }
}
