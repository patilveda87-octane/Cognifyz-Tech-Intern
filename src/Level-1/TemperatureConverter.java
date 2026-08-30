import java.util.Scanner;
public class TemperatureConverter {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("=======Temperature Converter=======");;
        System.out.print("Enter temperature value:");
        double temperature = sc.nextDouble();

        System.out.print("Enter unit (C for Celsius,F for fahrenheit): ");
        char unit = sc.next().toUpperCase().charAt(0);

        if (unit == 'C') {
            double fahrenheit = (temperature * 9 / 5) + 32;
            System.out.println("Temperature in Fahrenheit: " + fahrenheit + "°F");
        }
        else if (unit == 'F'){
            double celsius = (temperature - 32) * 5/9;
            System.out.println("Temperature in Celsius: " + celsius + "°C" );
                }
                else {
                    System.out.println("Invalid unit! Please enter C or F.");
                }
                sc.close();
            
        }
    }

