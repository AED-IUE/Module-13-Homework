


 /* This program displays the solution to the following exercise:
       
   
    Exercise 08.01 ( Sum elements column by column )
    " Write a method that returns the sum of all the elements in a specified column in a
         matrix using the following header:

         public static double sumColumn(double[][] m, int columnIndex)


  
    "

    
     --Written by Adrian Daniel with some autofill on VS Code--
   */

import java.util.Scanner;


public class Exercise08_01 {


   public static void main(String[] args) {
      double[][] m = new double[3][4];

      // Prompt the user to enter a 3-by-4 matrix
      Scanner input = new Scanner(System.in);
      System.out.println("Enter a 3-by-4 matrix row by row:");

      for (int i = 0; i < m.length; i++) {
         for (int j = 0; j < m[i].length; j++) {
            m[i][j] = input.nextDouble();
         }
      }


      int columnIndex; // Example: sum of the second column

      // Prompt the user to enter column index
      // For example only, we'll show the sum for all columns
      System.out.print("Enter a column index (0, 1, 2, or 3): ");
      columnIndex = input.nextInt();


      double sum = sumColumn(m, columnIndex);

      for (int i = 0; i < 4; i++) {
          System.out.println("Sum of the elements at column " + i + " is: " + sumColumn(m, i) );
      }
      

   } // End of main method
  





   /** Method for computing the sum of specified column index */
   public static double sumColumn(double[][] m, int columnIndex){
      
      double sum = 0;

      for (int i = 0; i < m.length; i++) {
         sum += m[i][columnIndex];
      }
      
      return sum;
   } // End of sumColumn method
   

}     