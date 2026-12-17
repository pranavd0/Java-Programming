/*
 * File Name        : AddTwoNumbersScanner.java
 * Description      : Reads two integers using Scanner and prints their sum.
 * Author           : Pranav Dhawale
 * Input            : Two integers from standard input
 * Output           : Sum of the two integers.
 * Algorithm        : Read two integers via Scanner.nextInt(), compute sum, and close Scanner.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

import java.util.Scanner;
class AddTwoNumbersScanner
{
    public static void main(String A[])
    {
        int no1=0, no2=0, ans=0;
        Scanner sobj= new Scanner(System.in);
        
        System.out.println("Enter first no");
        no1=sobj.nextInt();

        System.out.println("Enter second no");
        no2=sobj.nextInt();

        ans=no1+no2;
        System.out.println("Addition:"+ans);

        sobj.close();

    }

}
