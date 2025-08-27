

public class Student {
    int RollNumber;
    String Name;
    String Department;
    char section;

    public void studying(int No_of_hours){
        System.out.println("The student is studying for for " + No_of_hours);
    }
    public void playing(){
        System.out.println("Student is playing.");
    }

    public void displayInfo(){
        System.out.println("the name of the student is " + Name);
    }
    public static void main(String args[]){
        Student student1=new Student();
        Student student2=new Student();

        student1.Department="AI";
        student1.Name="Rohan";
        student1.RollNumber=1;
        student1.section='C';

        student2.Department="CSE";
        student2.Name="Piyush";
        student2.RollNumber=2;
        student2.section='A';

        student1.displayInfo();
        student1.playing();
        student1.studying(5);

        student2.displayInfo();
        student2.playing();
        student2.studying(7);
    }

    
    }