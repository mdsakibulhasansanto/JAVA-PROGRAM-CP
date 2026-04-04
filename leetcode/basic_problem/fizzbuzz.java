
package leetcode.basic_problem;

import java.util.Scanner;

public class fizzbuzz {

     static void main(String[]args){

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number");
        int number = sc.nextInt();

        for(int i = 0; i <= number; i++){
        
            if (i % 3 == 0) { 
                System.out.println("Fizzbuzz");
            } else {
  System.out.println(i);
            }
        }

     }
}