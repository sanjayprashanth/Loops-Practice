package LoopsPractice;

import java.util.Scanner;

public class ReverseNumber {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number");

        int num=obj.nextInt();

        int rev=0;

        while(num>0){

            int digit=num%10;
            rev=rev*10+digit;
            num=num/10;

        }

        System.out.println(rev);

    }
}
