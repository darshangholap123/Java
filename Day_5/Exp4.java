public class Exp4{

    public static void main(String[] args) {
        
    
try{
    int num = 0 ;
    int result = 10/num;
System.out.println(result);
}
catch (ArithmeticException e){
    System.out.println("Cannot divide by zero");
}

catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array position");
}
System.out.println("Program continues.");
    }
}