/*
 * File Name        : EvenOddIfElse.java
 * Description      : Checks whether an input integer is even or odd using if-else selection.
 * Author           : Pranav Dhawale
 * Input            : One integer from standard input
 * Output           : Even number or Odd number.
 * Algorithm        : Check divisibility using (No % 2 == 0) in an if-else branch.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.*;
public class EvenOddIfElse
{
    public static void main(String A[]) 
    {
        Scanner sobj=new Scanner(System.in);
        int No=0;

        System.out.println("Enter number");
        No=sobj.nextInt(); 

        if(No%2==0)
        {
            System.out.println("Even number");
        }
        else
        {
            System.out.println("Odd number");
        }
    }

}
