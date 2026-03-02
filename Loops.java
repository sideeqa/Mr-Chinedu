import java.util.Scanner;
public class Loops{
    public static void main (String... args){
        Scanner input = new Scanner(System.in);
        int count;
        for(count = 0; count < 10; count= count + 2){
                System.out.println("this is the for loop: " + count);
            
    
        }
                System.out.println();                    
                System.out.println("this is not a loop: " + count); 
                System.out.println();       

                      
         while(count <= 20){
           System.out.println("this is the while loop: " + count);
            count++;
        }
   } 


             
}
