package Chrono;

import java.util.Scanner;

public class main {
    public static void main(String[] args) throws InterruptedException {
        Chrono chrono = new Chrono("   ");
        Scanner scanner=new Scanner(System.in);
        Thread.sleep(1000);
        Chrono chrono1 = new Chrono();
        chrono1.start();
        System.out.println("donner un nbr : ");

    }
}
