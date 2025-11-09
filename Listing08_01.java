 /* This program displays the solution to the following exercise:
       
   
    Listing 8.1 ( PassTwoDimensionalArray.java )
    "    You can pass a two-dimensional array to a method just as you pass a one-dimensional
array. You can also return an array from a method. CodeAnimation 8.1 gives an example
with two methods. The first method, getArray(), returns a two-dimensional array and the
second method, sum(int[][] m), returns the sum of all the elements in a matrix.


    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */



      

   import java.util.Scanner;


   public class Listing08_01 {
  
 
      public static void main(String[] args) {
        int[][] m = getArray(); // Get an array

        // Display sum of elements
        System.out.println("The sum of all elements is " + sum(m));
      }



      public static int[][] getArray() {
         // Create a scanner
         Scanner input = new Scanner(System.in);

         // Enter array values
         int[][] m = new int[3][4];

         System.out.println("Enter " + m.length + " rows and " + 
                  m[0].length + " columns: ");
         
         for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[i].length; j++) {
                m[i][j] = input.nextInt();
            }
         }

         return m;
      }



      public static int sum(int[][] m) {
         int total = 0;
         for (int row = 0; row < m.length; row++) {
            for (int column = 0; column < m[row].length; column++) {
                total += m[row][column];
            }
         }

         return total;
      }





}     