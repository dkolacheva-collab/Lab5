import java.util.Scanner; ////import Scanner

/**
 * PrimeNumbers asks: 
 * 1) Create a Scanner to get user input. 
 * 2) Write a program that has two methods - main and testForPrime. 
 * 3) The program will tell the user whether the original number is prime or not prime. 
 * 4) Ask the user to calculate another number after each run. 
 * 5) Close Scanner. 
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 10/05/2025
 */
public class PrimeNumbers {
    public static void main (String[] args) {
        boolean isPrime; ////boolean var isPrime
        int number; ////int var number //original number to test
        String playAgain; ////String var playAgain  //string to test to calc another number
        
        Scanner keyboard = new Scanner(System.in); ////Create a Scanner object
        
        do {  //do{ //get program working first and then incorporate do while to play again
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: "); ////Display message to user, something like Enter a whole number>2 (ie 19) to test if prime
            number = keyboard.nextInt(); ////Create a Scanner object to get user input and assign to number 
            isPrime = testForPrime(number); ////set isPrime to the result of testForPrime(number)
            
            if (isPrime) { ////if else to test if isPrime.  Display number and whether prime.
                System.out.println(number + " is prime.");
            }
            else {
                System.out.println(number + " is not prime.");
            }
            ////Display message to test another number, something like Enter yes to test another number, no to quit
            System.out.print("Enter yes to test another number, no to quit. ");
            keyboard.nextLine();
            playAgain = keyboard.nextLine(); ////set playAgain to user choice 
        } while (playAgain.equalsIgnoreCase("yes")); //}//while to see if playAgain is String yes (recommend method that ignores case
        keyboard.close();
    }////end main

    /**
     * The testForPrime method will test whether a given number is a prime number or not.
     * @param number The given number is prime or not prime.
     * @return true if the number is prime, false if the number is not prime.
     */
    ////write header here for testForPrime.  Can be public or private, but needs to be static.  Return type? Needs 1 param
    public static boolean testForPrime(int number) {
        if (number<2) {
            return false;
        }
        ////int var inNumberSqRt gets input from user and takes square root.  this shortens the testing and makes more efficient
        int inNumberSqRt = (int) Math.sqrt(number); ////set inNumberSqRt to (int)Math.sqrt(param var).  NOTE:We need to cast as an int.
        
        ////boolean var isPrimeMeth set to true, assumes number is prime
        boolean isPrimeMeth = true;
        
        for(int i=2; isPrimeMeth && i<=inNumberSqRt; i++) { //declare and set int var to 2  //Can start here vs 1 for one less run
            if (number%i == 0) { ////create an if to see if inNumber is divisible by i
                isPrimeMeth = false; ////if true set isPrimeMeth=?
            }
        }
        ////return isPrimeMethod?
        return isPrimeMeth;
    }////end testForPrime
}//end Prime