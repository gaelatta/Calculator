package Calculator;

import java.util.Scanner;

//basic Calculator
public class Calc {
    public static void main(String[] args){

        double value1, value2, answer, answer2, answer3, answer4;
        //inputting numbers
        Scanner scanner=new Scanner(System.in);

        System.out.print("Enter the first value: ");
        value1=scanner.nextDouble();
        System.out.print("Enter the second value: ");
        value2=scanner.nextDouble();

        
        answer=value1 + value2;
        System.out.println("Answer: " + answer);

        answer2=value1-value2;
        
        answer3=value1/value2;

        answer4=value1*value2;
    }
}
/* choose add, substract, multiply, divide
if add then.....
user can quit use while loop
*/ 
