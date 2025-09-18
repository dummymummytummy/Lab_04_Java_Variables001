public class JavaVariables 
{
    public static void main(String[] args)
    {
        String name = "Prashna";
        int age = 19;
        double salary = 0;

        int valA = 34;
        int valB = 45;
        int valC = 23;
        int valD = 69;

        double valADbl = 34.5;
        double valBDbl = 45.5;
        double valCDbl = 23.5;
        double valDDbl = 69.5;

        double sumDbl = 0.0;
        double productDbl = 0.0;
        double quotientDbl = 0.0;
        double differenceDbl = 0.0;
        double modulusDbl = 0.0;

        int sum = 0;
        int product = 0;
        int quotient = 0;
        int difference = 0;
        int modulus = 0;


        sumDbl = valADbl + valBDbl;
        System.out.println("Sum of " + valADbl + " and " + valBDbl + " is:" + sumDbl);

        productDbl = valCDbl * valDDbl;
        System.out.println("Product of " + valCDbl + " and " + valDDbl + " is:" + productDbl);

        quotientDbl = valDDbl / valADbl;
        System.out.println("Quotient of " + valDDbl + " and " + valADbl + " is:" + quotientDbl);

        modulusDbl = valDDbl % valADbl;
        System.out.println("Modulus of " + valDDbl + " and " + valADbl + " is:" + modulusDbl);

        differenceDbl = valDDbl - valBDbl;
        System.out.println("Difference of " + valDDbl + " and " + valBDbl + " is:" + differenceDbl);
        System.out.println("                                                     ");

        sum = valA + valB;
        System.out.println("Sum of " + valA + " and " + valB + " is:" + sum);

        product = valC * valD;
        System.out.println("Product of " + valC + " and " + valD + " is:" + product);

        quotient = valD / valA;
        System.out.println("Quotient of " + valD + " and " + valA + " is:" + quotient);

        modulus = valD % valA;
        System.out.println("Modulus of " + valD + " and " + valA + " is:" + modulus);

        difference = valD - valB;
        System.out.println("Difference of " + valD + " and " + valB + " is:" + difference);
        System.out.println("                                                     ");
        System.out.println("You said your name is: " + name);
        System.out.println("You said your age is: " + age);
        System.out.println("You said your salary is: " + salary);
    }
}
