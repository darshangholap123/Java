public class PositiveValidator { 
    
    static void verify(int num)

    { if (num<=0)
        { 
            throw new IllegalArgumentException("Number must be positive.");
    }
    
    System.out.println("Valid positive number: " + num);

    }
public static void main(String[] args){
    try{ verify(16);

    }catch
    (IllegalArgumentException e){
        System.out.println(e.getMessage());
    }
}}
