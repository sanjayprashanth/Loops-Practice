package LoopsPractice;

import java.util.Scanner;

public class PrimeOrNot {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number");

        int num=obj.nextInt();

        boolean isPrime=true;

        if(num<=1){
            isPrime=false;
        }

        for(int i=2;i<num;i++){

            if(num%i==0){
                isPrime=false;
                break;

            }
        }

        if(isPrime){
            System.out.println(num+" is a Prime Nummber");
        }
        else{
            System.out.println(num+" is not a Prime Number");
        }



    }
}
