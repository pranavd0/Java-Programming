/*
 * File Name        : PackageImportDemo.java
 * Description      : Imports custom classes from Marvellous and Marvellous.Infosystem packages and invokes their methods.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : inside fun of PPA, inside fun of LB, inside fun of Python.
 * Algorithm        : Import PPA, LB, and Python packages, instantiate objects, and call methods.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 * Dependencies     : Marvellous.PPA, Marvellous.LB, and Marvellous.Infosystem.Python compiled via javac -d .
 */

import Marvellous.PPA;
import Marvellous.LB;
import Marvellous.Infosystem.Python;

class PackageImportDemo 
{
    public static void main(String A[])
    {
        PPA pobj=new PPA();
        LB lobj = new LB();
        Python pyobj=new Python();
        
        pobj.PPA_fun();
        lobj.LB_fun();
        pyobj.Python_fun();
    }    
}
