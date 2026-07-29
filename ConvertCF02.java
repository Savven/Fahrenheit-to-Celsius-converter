import java.util.Scanner;
public class ConvertCF02 {
    public static void main(String[] args) {
        
        // a method to get input, convert, and print
        convert(); 
    }
    //This method gets input from the user, convert, print
    public static void convert() {
		
        //Scanner that takes user input
        Scanner temp = new Scanner(System.in);

        //Prints out statement 
        System.out.println("Temperature: ");
        
        //Reads number and stores it as celsius
        double celsius = temp.nextDouble();
        
        resultTemp(celsius);
        
        //closes the scanner
        temp.close();	
    }
        // ========== INSERT YOUR CODE HERE ==========
    
        //This method converts the input from user
    public static void resultTemp(double celsius) {
        double fahrenheit = celsius * 1.8 + 32;
    
        //Prints out results for the converted celsius to fahrenheit
        System.out.println("In Fahrenheit, the temperature is "  + fahrenheit);
        // ===========================================        
    }
}