public class InstanceInitializerblock {
    
   
        static class Demo {
        static {System.out.println("1.Static block");}
                {System.out.println("2.Unnamed block");}

        Demo() {
                System.out.println("3.Constructur");
            }

        public static void main(String[] args) {
            System.out.println("Main Starts");
            new Demo();
        }
    }

}