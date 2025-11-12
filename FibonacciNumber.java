package LoopsPractice;

import java.util.Scanner;

public class FibonacciNumber {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number");

        int num=obj.nextInt();

        int a=0;
        int b=1;

        System.out.println("Fibonacci Series : ");

        for(int i=1;i<=num;i++){

            System.out.print(a + " ");
            int sum=a+b;
            a=b;
            b=sum;
        }

    }
}
