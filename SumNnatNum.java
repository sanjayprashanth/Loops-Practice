package LoopsPractice;

import java.util.Scanner;

public class SumNnatNum {

    public static void main(String[] args) {

        Scanner obj=new Scanner(System.in);

        System.out.println("Enter the Number");

        int num=obj.nextInt();

        int sum=0;

        for(int i=0;i<=num;i++){

            sum=sum+i;
        }

        System.out.println(sum);



    }
}
