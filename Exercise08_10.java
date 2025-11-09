 /* This program displays the solution to the following exercise:
       
   
    Exercise 08.10( Largest row and column )
    " Write a program that randomly fills in 0s and 1s into a 4-by-4 matrix, prints the matrix, and
         finds the first row and column with the most 1s.

    "

    
     --Written by Adrian Daniel with some autofill on VS Code--
   */




public class Exercise08_10 {



   /** Main method */
   public static void main(String[] args) {

      // Create a 4-by-4 matrix
      int[][] matrix = new int[4][4];

      // Fill the matrix with random 0s and 1s
      for (int i = 0; i < matrix.length; i++) {
         for (int j = 0; j < matrix[i].length; j++) {
            matrix[i][j] = (int)(Math.random()*2); 
         }
      }

      // Display the matrix with a method
      System.out.println("The random 4-by-4 matrix is:");
      displayMatrix(matrix);

      // Find the row with the most 1s
      int maxRowIndex = maxRow(matrix);
      System.out.println("The largest row index is: " + maxRowIndex);

      // Find the column with the most 1s
      int maxColIndex = maxColumn(matrix);  
      System.out.println("The largest column index is: " + maxColIndex);
       

   } // end of main method
  





   /** method to display matrix */
   public static void displayMatrix(int[][] matrix) {


      for (int i = 0; i < matrix.length; i++) {
         for (int j = 0; j < matrix[i].length; j++) {
            System.out.print(matrix[i][j] + " ");
         }
         System.out.println();
      }


   }// end of displayMatrix method






   /** Method to find row with most 1's */
   public static int maxRow(int[][] matrix) {
      int maxRowIndex = 0;
      int maxCount = 0;


      // Count 1s in each row
      for (int i = 0; i < matrix.length; i++) {
         int count = 0;
         for (int j = 0; j < matrix[i].length; j++) {
            if (matrix[i][j] == 1) {
               count++;
            }
         }
         if (count > maxCount) {
            maxCount = count;
            maxRowIndex = i;
         }
      }

      return maxRowIndex;


   } // end of maxRow method






   /** Method to find column with most 1's */
   public static int maxColumn(int[][] matrix) {
      int maxColIndex = 0;
      int maxCount = 0;

      for (int j = 0; j < matrix[0].length; j++) {
         int count = 0;
         for (int i = 0; i < matrix.length; i++) {
            if (matrix[i][j] == 1) {
               count++;
            }
         }
         if (count > maxCount) {
            maxCount = count;
            maxColIndex = j;
         }
      }

      return maxColIndex;


   } // end of maxColumn method




}     