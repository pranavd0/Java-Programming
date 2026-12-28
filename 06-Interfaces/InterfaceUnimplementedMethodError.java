/*
 * File Name        : InterfaceUnimplementedMethodError.java
 * Description      : Educational negative example showing compile-time error when a concrete class omits an interface method.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Compile-time error (Hello is not abstract and does not override abstract method fun()).
 * Algorithm        : Declare class Hello implementing Demo without defining fun().
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 * Assumptions      : Intentionally fails compilation to demonstrate interface contract enforcement.
 */

interface Demo
{
    int no1=11;
    void fun();
}

class Hello implements Demo
{
    // Error: unimplemented abstract method fun()
}

public class InterfaceUnimplementedMethodError {
    public static void main(String[] args) {
        
    }
}
