import java.util.Scanner; ////import Scanner
import java.io.*;  ////Note - Since we are using multiple classes from java.io, we can use the * wildcard vs listing each individually.  Any 2+, it is best to use *

/**
 * GradesProcessing asks: 
 * 1) Create a Scanner to get user input. 
 * 2) Create the file for I/O classes. 
 * 3) Write a program that has three methods - getInFile, getOutFile, and processFile. 
 * 4) The program will read the values from the text input file. 
 * 5) The output file will show 3 sets of grades including the lowest, highest, and average scores. 
 * 6) Close Scanner.
 * 
 * @author Daniela Kolacheva, dkolacheva@student.sdccd.edu
 * @version v1.0
 * @since 10/05/2025
 */
public class GradesProcessing {
    public static void main (String[] args) throws IOException{  ////look how small main() is when we divide and conquer into (resusable) methods!  Only 4 lines!!!
        String inFile,  outFile; ////String vars inFile, outFile for the file names
        inFile = getInFile(); ////set inFile using getInFile()
        outFile = getOutFile(); ////set outFile using getOutFile()
        processFile(inFile, outFile); ////call processFile() with inFile and outFile as arguments
    }////end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of file from Scanner
     */
    public static String getInFile(){
        String fileName; ////create String var
        Scanner keyboard = new Scanner(System.in); ////Create Scanner object tied to System.in (ie keyboard)
        
        System.out.print("Enter the name of the input file (ie input.txt): "); ////message to user like-Enter the name of the input file (ie input.txt).  
        fileName = keyboard.nextLine(); ////Assign to String var from above via keyboard.nextLine()
        
        ////create File var
        File inputFile = new File(fileName); ////create a new File object with String var from above as argument and assign to File var from above
        
        while (!inputFile.exists()) { ////create a while loop pit to ensure that file .exists (remember if it exists, you don't need to be in the pit.  Think ! here
            System.out.println("Enter the name of the input file (ie input.txt): "); ////repeat message to user like-Enter the name of the input file (ie input.txt).
            fileName = keyboard.nextLine(); ////Assign to String var from above via .nextLine()
            inputFile = new File(fileName); ////repeat create a new File object with temp as argument and assign to File var from above
        }
        return fileName; ////return String var from above
        }
    /**
     * Uses Scanner to get and return output file name
     * @return name of file from Scanner
     */
    public static String getOutFile() { ////create a method to generate and return a String for the output file name. 
        Scanner keyboard = new Scanner(System.in); ////Create a Scanner object tied to System.in (ie keyboard)
        System.out.print("Enter the name of the output file (ie output.txt): "); ////Message to user
        return keyboard.nextLine(); ////return keyboard.nextLine() 
    }
        
    /**
     * The processFile method will process the input file calculating 
     * letter grades, highest, lowest, and average scores.
     * The method will also show results through output file.
     * @param inFile the input file containing grade scores.
     * @param outFile the output file showing results.
     */   
    ////create a void processFile method with 2 String parameters.  Since working with File, will need throws IOException 
    public static void processFile(String inFile, String outFile) throws IOException {
        ////vars section
        int number; ////int var number to assign from Scanner input
        int As, Bs, Cs, Ds, Fs, min, max; ////int var accumulators for As,Bs,Cs,Ds,Fs,min,max
        int total, count; ////int vars for total,count
        double avg; ////double var for avg
        int set = 1; ////int var set for each line of grades with 1 assigned
        
        ////Scanner and PrintWriter streams section
        File input = new File(inFile); ////create File object to create a file from inFileName param
        Scanner inputFile = new Scanner(input); ////create Scanner object with File object from above.  NOTE-You know this will work based on while pit in getInFile()
        
        ////create PrintWriter object with inOutFile from method param.
        PrintWriter outputFile = new PrintWriter(outFile); ////NOTE-PrintWriter creates a new file or overwrites an existing file if using FileWriter.
        
        while (inputFile.hasNextLine()) { ////outer while loop to test if Scanner object .hasNextLine()
            As=Bs=Cs=Ds=Fs=count=0; ////set As=Bs=Cs=Ds=Fs=count=0 since new line of scores to average
            avg = 0.0; ////set average to 0.0 since new line of scores to average
            
            String line = inputFile.nextLine();
            Scanner lineScanner = new Scanner(line);
            
            ////set number var to Scanner object using nextInt()
            number = lineScanner.nextInt();
            min=max=number; ////set min=max=number
            total=count=0; ////set total=count=0
            while (number !=-1) { ////inner while loop looking for sentinel (-1).  -1 will cause while loop to stop reading.  Think how you will use ! here
                if (number<min) { ////if(number<min)
                    min=number; ////set min to number
                }
                if (number>max) { ////repeat the same except for max this time 
                    max=number;
                }
                count++; ////increment count since you will use this as the denominator to calculate average
                total+=number; ////add number to the total accumulator.  Think += here
                
                ////if-else if section to set increment the proper letter grade accumulators //account for all letter grades
                if(number>=90) {
                    As++;
                }
                else if (number>=80) { ////else if (number>=80)
                    Bs++; ////increment Bs
                }
                else if (number>=70) { ////else if (number>=70)
                     Cs++; ////increment Cs
                }
                else if (number>=60) { ////else if (number>=60)
                    Ds++; ////increment Ds
                }
                else {
                    Fs++; ////increment Fs
                }
                ////need to read in the next number using Scanner object with .nextInt().  You are in a while pit to process each grade for each line
                if (lineScanner.hasNextInt()) {
                    number = lineScanner.nextInt();
                }
                else {
                    break;
                }
            } ////end while
            
            outputFile.println();
            //Write to the PrintWriter object (ie outStream) like you would to the screen (ie .println("Set " + set + " of grades calculated")
            outputFile.println("Set " + set + " of grades calculated");
            set++; ////set++;
            
            if (count == 0) { ////if to determine whether a line with -1 only, if so, count is still 0
                outputFile.println("No grades to average"); ////print to PrintWriter object, No grades to average
            }
            else { ////else
                outputFile.println("Number of As: " + As); ////print to PrintWriter object, Number of As: along with the value in the As accumulator
                outputFile.println("Number of Bs: " + Bs); ////repeat above for Bs
                outputFile.println("Number of Cs: " + Cs); ////repeat above for Cs
                outputFile.println("Number of Ds: " + Ds); ////repeat above for Ds
                outputFile.println("Number of Fs: " + Fs); ////repeat above for Fs
                
                outputFile.println("The high score was: " + max); ////print to PrintWriter object, The high score was: along with the value in max
                outputFile.println("The low score was: " + min); ////repeat above but for min
                avg = (double) total/count; ////compute avg. NOTE-Both total and count are integers.  You will need to cast here (double).
                outputFile.printf("The avg score is: %.1f%n", avg); ////print to PrintWriter object, The avg score is: nicely formatted to 1 decimal place
            } ////end else
        } ////end while for each line
        System.out.println("Grade processing is completed."); ////message out to the console screen (System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at: " + outFile); ////Perhaps a message out to console screen, You can retrieve the output file at, <output file location>
        
        //close the inStream and outStream using the .close() for each
        inputFile.close();
        outputFile.close();
    }//end processFile()
}//end Grades class