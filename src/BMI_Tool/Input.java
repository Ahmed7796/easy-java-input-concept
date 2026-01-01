package BMI_Tool;

import java.util.Scanner;
// "EASY INPUT" class.
public class Input {
    
    private static final Scanner scanner = new Scanner(System.in);
        
    public static String readString(String prompt){
        
        System.out.print(prompt);
        return scanner.nextLine();
    
    }
    //Reads positive non-zero integers only.:
    public static int readInt(String prompt){
    int value = 0;
    boolean isValid = false;
    do{
        System.out.print(prompt);
        try{
            
            value = Integer.parseInt(scanner.nextLine());
            isValid = true;
            
            if (value <= 0){
            System.out.println("Please enter a positive non-zero integer");}
        }catch(NumberFormatException e){ 
           System.out.println("Please enter an integer.");
            
        }
    }while(0 >= value || !isValid);
        return value;
    }
    //Reads positive non-zero values only.
    public static double readDouble (String prompt){
    double value = 0;
    boolean isValid = false;
    do{
        System.out.print(prompt);
        try{
            value = Double.parseDouble(scanner.nextLine());
            isValid = true;
            if (value <= 0 ){
                System.out.println("Please enter a positive non-zero value.");
            }
        }catch(NumberFormatException e){
            System.out.println("Invalid input, please enter a floating decimal point number");
        }
    }while( 0 >= value || !isValid);
        return value;
    }
}
