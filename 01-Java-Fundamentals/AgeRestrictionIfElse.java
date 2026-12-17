/*
 * File Name        : AgeRestrictionIfElse.java
 * Description      : Checks age restriction (< 18) using an if-else conditional statement.
 * Author           : Pranav Dhawale
 * Input            : Age as an integer from standard input
 * Output           : Not Allowed or Allowed.
 * Algorithm        : Evaluate (No < 18) in an if-else statement.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.*;
public class AgeRestrictionIfElse
{
    public static void main(String A[]) 
    {
        Scanner sobj=new Scanner(System.in);
        int No=0;
        
        System.out.println("Enter Your Age");
        No=sobj.nextInt(); 

        if(No<18)
        {
            System.out.println("Not Allowed");
        }
        else
        {
            System.out.println("Allowed");
        }
    }
}
