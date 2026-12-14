public class throwcode {

    public static void main(String[] args){
        int age =13;
        if(age<20) {
            throw new IllegalArgumentException("Age must be 18 or above.");
        }
    }
    
}
