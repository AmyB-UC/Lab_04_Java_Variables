//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main
{
    public static void main(String[] args)
    {
        int intOperandA = 7;
        int intOperandB = 1;
        int intSum = 12;
        int intProduct = 16;
        int intDifference = 4;
        int intQuotient = 22;
        int intModulo = 9;

        double doubleOperandA = 6.5;
        double doubleOperandB = 1.5;
        double doubleSum = 12.5;
        double doubleProduct = 16.5;
        double doubleDifference = 4.5;
        double doubleQuotient = 22.5;
        double doubleModulo = 9.5;

        intSum = intOperandA + intOperandB;
        intDifference = intOperandA - intOperandB;
        intProduct = intOperandA * intOperandB;
        intQuotient = intOperandA / intOperandB;
        intModulo = intOperandA % intOperandB;

        System.out.println("The sum of " + intOperandA + " and " + intOperandB + " is: " + intSum);
        System.out.println("The difference of " + intOperandA + " and " + intOperandB + " is: " + intDifference);
        System.out.println("The product of " + intOperandA + " and " + intOperandB + " is: " + intProduct);
        System.out.println("The quotient of " + intOperandA + " and " + intOperandB + " is: " + intQuotient);
        System.out.println("The modulo of " + intOperandA + " and " + intOperandB + " is: " + intModulo);

        System.out.println("The sum of " + doubleOperandA + " and " + doubleOperandB + " is: " + doubleSum);
        System.out.println("The difference of " + doubleOperandA + " and " + doubleOperandB + " is: " + doubleDifference);
        System.out.println("The product of " + doubleOperandA + " and " + doubleOperandB + " is: " + doubleProduct);
        System.out.println("The quotient of " + doubleOperandA + " and " + doubleOperandB + " is: " + doubleQuotient);
        System.out.println("The modulo of " + doubleOperandA + " and " + doubleOperandB + " is: " + doubleModulo);

    }
}
