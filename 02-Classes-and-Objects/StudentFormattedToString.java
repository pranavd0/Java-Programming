/*
 * File Name        : StudentFormattedToString.java
 * Description      : Formats Student record fields (Rno, Name, Marks, City) via overridden @Override toString().
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : 11 | Amit | 89.78 | Pune
 * Algorithm        : Override toString() to concatenate Student fields separated by pipes.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    @Override 
    public String toString()
    {
        return Rno+" | "+Name+" | "+Marks+" | "+City;
    }
}

class StudentFormattedToString
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Amit";
        sobj.Marks = 89.78f;
        sobj.City = "Pune";

        System.out.println(sobj);   // Implicite call to toString
    }
}
