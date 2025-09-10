//Name: Labiqa Salman
//Reg no# SP25-BCS-058
//Task 1

class Student{
  private String name;
  private double gpa;
  private String email;  


  void display(){
   System.out.println("Name: "+ name);
   System.out.println("GPA: "+ gpa);
   System.out.println("Email: "+ email);
  }
}

public class StudentTest{
  public static void main(String[] args){
  Student s1 = new Student();
  s1.display();
  
 }


}