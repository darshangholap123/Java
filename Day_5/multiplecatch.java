public class multiplecatch {

    public static void main(String[] args) {
        try {
            int[] value = {10,20};
        System.out.println(value[5]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid array position");
        }catch (Exception e) {
         System.out.println("Some other problem occured.");
        }
    }
    
}
