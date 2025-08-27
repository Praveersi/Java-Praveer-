

public class Class2 {
    int RollNumber;
    private String Name;
    protected String Department;
    char section;
    static String CollegeName = "KIET";

    public Class2(int RollNumber , String Name, String Department, char section){
        this.RollNumber = RollNumber;
        this.Name =Name;;
        this.Department = Department;
        this.section = section;
    }


    public void studying(int hours){
        System.out.println("the student is studying for " +hours);
    }
    public void playing(){
        System.out.println("Student is playing");
    } 
    public void displayInfo(){
        System.out.println("The name of the student is " +Name + "Name of college is " + CollegeName);
    }
    public static void main(String args[]){
        Class2 student1 = new Class2(1 , "Rohit" , "AI" , 'C');
        Class2 student2 = new Class2(2, "Mohan" , "CSE" , 'A');
        student1.CollegeName = "IIT";
        student1.Department= "AI";
        student1.Name = "Rohan";
        student1.RollNumber=1;
        student1.section= 'C';
        student1.displayInfo();
        student1.playing();
        student1.studying(5);
        student2.displayInfo();
        student2.playing();
        student2.studying(8);
        
    }
    Public void payFee(){
        System.out.println("The Student"+Name"has paid the tution fees");
    }
    

}
