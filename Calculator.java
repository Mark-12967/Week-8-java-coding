import java.util.Scanner;
public class Calculator {
    public static void main(String[] args) {
        System.out.println("This is starter code.");
        Scanner scan = new Scanner(System.in);
        int num1;
        int num2;
        char op;

        System.out.println("Input:");
        num1 = scan.nextInt();
        num2 = scan.nextInt();
        op = scan.next().charAt(0);

        if (num1 < 0 || num1 > 9 || num2 < 0 || num2 > 9) {
            System.out.println("Expected Output: " + "Invalid number ");
            return;
        }

        String[] words = {"zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine"};

        String Operation = "";
        Boolean validOp = true;
        int result = 0;

        switch (op) {
            case '+':
                Operation = words[num1] + " plus " + words[num2];
                result = num1 + num2;
                break;
            case '-':
                Operation = words[num1] + " minus " + words[num2];
                result = num1 - num2;
                break;
            case '*':
                Operation = words[num1] + " multiplied by " + words[num2];
                result = num1 * num2;
                break;
            case '/':
            if (num2 == 0) {
                System.out.println("Division by zero is not allowed" );
                return;
            }
            Operation = words[num1] + " divided by " + words[num2];
            result = num1 / num2;
                break;
            case '^':
            Operation = words[num1] + " to the power of " + words[num2];
            result = (int) Math.pow(num1, num2);
            break;
            default:
            validOp = false;
        }
            

       if (validOp == true)
       System.out.println(" Expected Output: " + "" + Operation + " is " + result);
       else 
         System.out.println("Expected Output: " + "" + "Invalid operator ");
    }
    

}
