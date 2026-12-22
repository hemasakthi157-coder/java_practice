class Student{
    String rollno;
    String name;
    String dept;
    String Batch;
    long phone_no;
    public Student(String rollno, String name, String dept, String batch ){ {
        this.rollno = rollno;
        this.name = name;
        this.dept = dept;
        this.Batch = batch;
    }
}
   /// public Student(){
    ///    this.rollno = " ";
       /// this.name = " ";
        ///this.dept = " ";
        //this.Batch = " ";
   // }
    void displayStudent(){
        System.out.println("Rollno:" + rollno);
        System.out.println("Name:" + name);
        System.out.println("Dept:" + dept);
        System.out.println("Batch:" + Batch);
    }
}

public class RecordStudent {
    public static void main (String[] args){
      //  Student stu= new Student();
        Student hema=new Student ("24IT017","HEMA","IT","2024");
      //  stu.displayStudent();
         hema.displayStudent(); 
    } 

}

