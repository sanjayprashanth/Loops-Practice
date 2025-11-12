package LoopsPractice;

import java.util.Scanner;

public class EvenNumbers {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);
        System.out.println("Enter the Number");
        int num=obj.nextInt();

        for(int i=0;i<=num;i++){

            if(i%2==0){
                System.out.println(i);
            }
        }

    }
}
