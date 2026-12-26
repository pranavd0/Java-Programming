/*
 * File Name        : RuntimePolymorphismDispatch.java
 * Description      : Demonstrates runtime polymorphism (dynamic method dispatch) via Base reference holding Derived object.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Derived fun, base gun, Derived sun, base run.
 * Algorithm        : Upcast Derived to Base reference and invoke overridden and inherited methods.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Base
{
    int i,j;

    void fun()                                //1000
    {   System.out.println("base fun");    }

    void gun()                                //2000
    {   System.out.println("base gun");    }

    void sun()                                //3000
    {   System.out.println("base sun");    }

    void run()                                //4000
    {   System.out.println("base run");    }    
}

class Derived extends Base
{
    int x;

    void fun()                              //5000
    {   System.out.println("Derived fun");    }

    void sun()                              //6000
    {   System.out.println("Derived sun");    }

    void mun()                              //7000
    {   System.out.println("Derived mun");    }

    void bun()                              //8000
    {   System.out.println("Derived bun");    }    
}

class RuntimePolymorphismDispatch
{
    public static void main(String A[]) 
    {
        Base bp=new Derived();
        
        bp.fun();
        bp.gun();
        bp.sun();
        bp.run();
        //bp.mun();  //error
        //bp.bun();  //error
    }
}
