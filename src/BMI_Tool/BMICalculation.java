package BMI_Tool;
/*

Input format: (Thanks to Input Class!);
VarType VarName = Input.readVarType("SomePrompt");

*/
public class BMICalculation {
    
    public static void main(String[] args) {
        //Accept User Input + Validation:
        String name = Input.readString("Enter your name: ");
        int age =   Input.readInt("Enter your age: ");
        double weight = Input.readDouble("Enter your weight (in KGs): ");
        double height = Input.readDouble("Enter your height (in cm): ");
        //Initialize BMI object:
        BMI bmi = new BMI(height, weight);
        //Calculate BMI:
        double BMIval = bmi.calcBMI(height, weight);
        //Classify the BMI:
        String BMIclass = bmi.classifyBMI(height, weight);
        
        System.out.println("Hello, "+name+"! You are "+age+" years old. Your weight is: "+weight+
                " Kilograms. And your height is "+height+" Centimetres. Your Body Mass Index (BMI) is: "+BMIval+" kg/m^2. Which is classified as "+BMIclass);
    
    }
    
}
