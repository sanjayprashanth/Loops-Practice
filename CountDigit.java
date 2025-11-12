package LoopsPractice;

import java.util.Scanner;

public class CountDigit {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number");

        int num=obj.nextInt();

        int count=0;

        while(num>0){

            int digit=num%10;
            num=num/10;
            count++;
        }

        System.out.println(count);

    }
}
