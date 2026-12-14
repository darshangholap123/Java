public class StaticVariable {
    public static void main(String[] args){

        class Student{ 
            static String institute = "The Tech Forge Academy";
            int rollNo;

        Student(int rollNo){
            this.rollNo = rollNo;}

            static void showInstitute(){
            System.out.println(institute);
        }
        }

        Student.showInstitute();
        
        Student a = new Student(101);
        Student b = new Student(102);
        
        a.rollNo=30;

        System.out.println("Student A roll No:"+ a.rollNo);
        System.out.println("Student B roll No:"+ b.rollNo);
        
    }
}
