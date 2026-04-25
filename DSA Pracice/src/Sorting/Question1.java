package Sorting;

import java.util.Scanner;

public class Question1 {

    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Number :");
        counter counter =new counter(sc.nextInt());
        Thread Odd=new Thread(counter::printOdd);
        Thread Even=new Thread(counter::printEven);
        Odd.start();
        Even.start();
    }
}
class counter {
    int value = 1;
    int n;

    public counter(int n) {
        this.n = n;
    }

    synchronized void printOdd() {
        while (value <= n) {
            if (value % 2 == 1) {
                System.out.println("odd : " + value);
                value++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    synchronized void printEven() {
        while (value <= n) {
            if (value % 2 == 0) {
                System.out.println("even :"+value);
                value++;
                notify();
            } else {
                try {
                    wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }
}