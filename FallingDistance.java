import java.util.Scanner; ////import Scanner

/**
 * FallingDistance asks: 
 * 1) Create a Scanner to get user input. 
 * 2) Write a program that has two methods - main and distance. 
 * 3) Input the main method that accepts an object's falling time as an argument. 
 * 4) Output the distance method that returns the distance the object has fallen during that time interval. 
 * 5) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 10/05/2025
 */

public class FallingDistance {
    ////public constant for acceleration
    public static final double ACCELERATION = 9.8;  
    public static void main (String[] args) {
        ////create Scanner object
        Scanner keyboard = new Scanner(System.in);
        double distance; ////double var for distance
        int numOfSecs; ////int var for numOfSecs
        
        ////Display Please enter how many seconds to compute:
        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt(); ////get input from user for numOfSecs
        
        //Display Time(secs) Distance(m) such that the output lines up nicely. Think escape chars here (ie \t Possibly add ========= under Time and Distance
        System.out.println("Time(secs)\tDistance(m)");
        System.out.println("=========\t=========");
        
        ////for loop that runs for each second
        for (int t = 1; t<=numOfSecs; t++) {
            distance = getDistance(t); ////distance is assigned by getDistance() that passes current second from for loop
            System.out.printf("%-10d\t%.1f%n", t, distance); ////Display current second and distance with nice formatting (2 dec places for distance).  printf will work well here
        }
        keyboard.close();
    }////end main
    /**
     * The getDistance method accepts an argument of the time an object has been falling and returns the distance the object has fallen.
     * @param seconds The time in seconds the object has been falling.
     * @return The distance in meters the object has fallen.
     */
    //Create getDistance header with correct return type and parameter. Since static method is calling, must be static. Can be public or private the body just needs to be a single statement, a return that calculates distance. See Lab5 for the formula 
    public static double getDistance(int numOfSeconds) {
        return 0.5*ACCELERATION*Math.pow(numOfSeconds, 2); ////distance=0.5*g*t2 where g=9.8. Hint: You can use Math.pow(numOfSecs,2) for t^2
    }
}////end class