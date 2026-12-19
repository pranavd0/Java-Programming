/*
 * File Name        : StudentCustomToString.java
 * Description      : Demonstrates implicit invocation of an overridden toString() method on a Student object.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Inside toString Method
 * Algorithm        : Override toString() on Student and print the object reference.
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;

    public String toString()
    {
        return "Inside toString Method";
    }
}

class StudentCustomToString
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
