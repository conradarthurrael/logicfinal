package binaryconversion;
import java.util.Scanner;
public class Binaryconversion {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String condition;
        int option;
        do{
        System.out.println("--------------------");
        System.out.println("BINARY CONVERSION");
        System.out.println("--------------------");
        System.out.println("1. Binary to Decimal");
        System.out.println("2. Binary to Octal");
        System.out.println("3. Binary to Hexadecimal");
        System.out.println("4. Decimal to Binary");
        System.out.println("5. Octal to Binary");
        System.out.println("6. Hexadecimal to Binary");
        System.out.println("7. Exit");
        System.out.println("--------------------");
        System.out.println("Enter Option: ");
        option = scan.nextInt();
        switch(option){
            case 1:
                System.out.println("Enter a binary number: ");
                String binary1=scan.next();
                try{
                    int decimal = Integer.parseInt(binary1, 2);
                    System.out.println("Decimal equivalent is: "+decimal);
                }
                catch(NumberFormatException e){
                    System.out.println("Invalid binary number!");
                }
                break;
            case 2:
                System.out.println("Enter a binary number: ");
                String binary2 = scan.next();
                
                int decimal2 = Integer.parseInt(binary2, 2);
                        String octal = Integer.toOctalString(decimal2);
                        System.out.println("Octal equivalent is: "+octal);
                break;
            case 3:
                System.out.println("Enter a binary number: ");
                String binary3 = scan.next();
                
                int decimal3 = Integer.parseInt(binary3, 2);
                String hexadecimal = Integer.toHexString(decimal3).toUpperCase();
                System.out.println("Hexadecimal equivalent is: "+hexadecimal);
                break;
            case 4:
                System.out.println("Enter a decimal number: ");
                int decimal4 = scan.nextInt();
                String binary4 = Integer.toBinaryString(decimal4);
                System.out.println("Binary equivalent is: "+binary4);
                break;
            case 5:
                System.out.println("Enter an octal number: ");
                String octal2 = scan.next();
                int decimal5 = Integer.parseInt(octal2, 8);
                String binary5 = Integer.toBinaryString(decimal5);
                System.out.println("Binary equivalent is: "+binary5);
                break;
            case 6:
                System.out.println("Enter a hexadecimal number: ");
                String hexadecimal2 = scan.next();
                int decimal6 = Integer.parseInt(hexadecimal2, 16);
                String binary6 = Integer.toBinaryString(decimal6);
                System.out.println("Binary equivalent is: "+binary6);
                break;
            case 7:
                System.out.println("Thank you for using the program!");
                break;
        }
            System.out.println("Do you want to make another action?: ");
            condition=scan.next();
        }
        while(condition.equalsIgnoreCase("yes"));
    }
    
}
