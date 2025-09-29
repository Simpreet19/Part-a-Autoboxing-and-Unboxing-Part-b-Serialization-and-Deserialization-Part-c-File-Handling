package AutoboxingSerializationFilehandling;

public class SumUsingAutoboxing {
    public static void main(String[] args) {
        // Autoboxing: int → Integer
        Integer num1 = 10;  // compiler does Integer.valueOf(10)
        Integer num2 = 20;

        // Unboxing: Integer → int
        int sum = num1 + num2; // compiler does num1.intValue() + num2.intValue()

        System.out.println("Sum of " + num1 + " and " + num2 + " = " + sum);
    }
}
