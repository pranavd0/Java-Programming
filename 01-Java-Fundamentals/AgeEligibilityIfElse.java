/*
 * File Name        : AgeEligibilityIfElse.java
 * Description      : Checks age eligibility (>= 18) using an if-else conditional statement.
 * Author           : Pranav Dhawale
 * Input            : Age as an integer from standard input
 * Output           : Allowed or Not Allowed.
 * Algorithm        : Evaluate (No >= 18) in an if-else statement.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.*;
public class AgeEligibilityIfElse
{
    public static void main(String A[]) 
    {
        Scanner sobj=new Scanner(System.in);
        int No=0;
        
        System.out.println("Enter Your Age");
        No=sobj.nextInt(); 

        if(No>=18)
        {
            System.out.println("Allowed");
        }
        else
        {
            System.out.println("Not Allowed");
        }
    }
}
