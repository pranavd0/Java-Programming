/*
 * File Name        : StudentDefaultToString.java
 * Description      : Demonstrates printing a Student object using the default Object.toString() representation.
 * Author           : Pranav Dhawale
 * Input            : None
 * Output           : Student@<hexHash> default representation.
 * Algorithm        : Populate Student fields directly and pass object to System.out.println().
 * Time Complexity  : O(1)
 * Space Complexity : O(1)
 */

class Student
{
    public int Rno;
    public String Name;
    public float Marks;
    public String City;
}

class StudentDefaultToString
{
    public static void main(String A[])
    {
        Student sobj = new Student();

        sobj.Rno = 11;
        sobj.Name = "Amit";
        sobj.Marks = 89.78f;
        sobj.City = "Pune";

        System.out.println(sobj);
    }
}
