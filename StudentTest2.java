//Name: Labiqa Salman
//Reg no# SP25-BCS-058
//Task 2

class Student{
  private String name;
  private double gpa;
  private String email;  
    
  Student(String name, double gpa, String email){
      setName(name);
      setGpa(gpa);
      setEmail(email); 
  }

  public void setName(String name){
      this.name = name;
  }

  public String getName(){
    return name;
  }

  public void setGpa(double gpa){
      this.gpa = gpa;
  }

  public double getGpa(){
      return gpa;
  }

  public void setEmail(String email){
      this.email = email;
  }

  public String getEmail(){
     return email;
  }
  void display(){
   System.out.println("Name: "+ getName());
   System.out.println("GPA: "+ getGpa());
   System.out.println("Email: "+ getEmail());
  }
}

public class StudentTest2{
  public static void main(String[] args){
  Student s1 = new Student("Sara",3.5,"abc@gmail.com");
  //s1.setName("Sara");
  //s1.setGpa(3.45);
  //s1.setEmail("abc@gmail.com");
  s1.display();
  
 }


}