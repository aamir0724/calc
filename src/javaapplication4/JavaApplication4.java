/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication4;

/**
 *
 * @author ap911
 */
import java.util.Scanner;
public class JavaApplication4{
    public static void main(String[] args){
       Scanner calculator = new Scanner (System.in);
       System.out.println("enter the first digit :");
       double num1= calculator.nextDouble();
         System.out.println("select the operator you want to use(+,-,/,*");
         char aamir=calculator.next().charAt(0);
         System.out.println("enter the second digit :");
       double num2= calculator.nextDouble();
       double result = 0;
       
       switch (aamir){
           case '+' :
               result=num1+num2;
               break;
               case '-' :
               result=num1-num2;
               break;
               case '/' :
               result=num1/num2;
               break; 
               case '*' :
               result=num1*num2;
               break;
               default :
                   System.out.println("invalid operator chosen please try again and choose from the given options only");
                   
       }
         System.out.println("result is : " +result );      
         
       
    }
}