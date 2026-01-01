package BMI_Tool;

public class BMI {
    
    private final double height;
    private final double weight;
    private String BMIclass;
    
    public BMI(double height, double weight){
        this.height = height;
        this.weight = weight;
}

    
    public double calcBMI(double height, double weight){
    return weight / ((height/100)*(height/100));
    }
    
    public String classifyBMI(double height,double weight)
    {   
        double BMI = calcBMI(height, weight);
        if(BMI < 18.5){
            BMIclass = "Underweight";
        }else if(BMI <= 24.9 ){
            BMIclass = "Acceptable Weight";
        }else if(BMI <= 29.9){
            BMIclass = "Slightly Overweight";
        } else if(BMI <= 34.9){
            BMIclass = "Medically Obese I";
        }else if(BMI <= 39.9){
            BMIclass = "Medically Obese II";
        }else if (BMI > 40){
            BMIclass = "Extreme Obesity";
        }
            return BMIclass; 
    }
    
}
