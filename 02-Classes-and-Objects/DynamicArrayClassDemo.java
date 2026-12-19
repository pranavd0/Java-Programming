/*
 * File Name        : DynamicArrayClassDemo.java
 * Description      : Encapsulates a dynamically sized integer array inside a Number class with Accept and Display methods.
 * Author           : Pranav Dhawale
 * Input            : 5 integers from standard input
 * Output           : Elements of the array printed one per line.
 * Algorithm        : Allocate int array in constructor, populate via Scanner, display elements, and dereference.
 * Time Complexity  : O(n)
 * Space Complexity : O(n)
 */

import java.util.Scanner;

class Number
{
    private int Arr[];
    
    public Number(int iSize)
    {
        Arr = new int[iSize];
    }

    public void Accept()
    {
        Scanner scanner = new Scanner(System.in);
        int iCnt = 0;

        System.out.println("Enter the elements : ");

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            Arr[iCnt] = scanner.nextInt();
        }
    }

    public void Display()
    {
        int iCnt = 0;

        System.out.println("Elements of the array are :");

        for(iCnt = 0; iCnt < Arr.length; iCnt++)
        {
            System.out.println(Arr[iCnt]);
        }
    }
}

class DynamicArrayClassDemo
{
    public static void main(String A[])
    {
        Number nobj1 = new Number(5);

        nobj1.Accept();
        nobj1.Display();

        nobj1 = null;
        System.gc();
    }
}
