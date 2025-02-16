package com.crio.qcalc;

public class Debug {
    public static void main(String[] args) {
        // int a = 10;
        // int b = 20;
        // int output = sum(a, b);
        // System.out.println(output);
        // geeting("Hi");
        reverse();
    }

    public static void reverse(){
        int num = 789;
        int reversednum = 0;
        int remainder;
        while (num != 0) {
            remainder = num % 10;
            reversednum = reversednum * 10 + remainder;
            num /= 10;
        }
        System.out.println("Reversed number is "+ reversednum);
    }


    public static int sum(int num1, int num2){
        int result = num1 + num2 ;
        System.out.println(result);
        return result;
    }

    public static void geeting(String message){
        System.out.println("sending the greeting message");
        System.out.println(message);
    }
}