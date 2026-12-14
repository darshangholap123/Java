package twodimensionalarray;

public class code1 {

    public static void main(String[]args){

        int[][]arr={{10,20,30,40,50},{60,70,80,90,100}};

        for(int row=0 ; row <arr.length;row++){
            for(int col=0 ; col <arr[row].length;col++){
                if(row == 0 && col == 3){
                    System.out.println(arr[row][col]);
                }
            }
        }  chukla ahe
    }
    
}
