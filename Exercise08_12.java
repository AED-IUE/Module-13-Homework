 /* This program displays the solution to the following exercise:
       
   
    Exercise 08.12( Financial application: compute tax )
    "Rewrite [Listing] 3.5, ComputeTax.java, using arrays. For each filing status, there are six tax rates.
      Each rate is applied to a certain amount of taxable income. For example, from the taxable income of
      $400,000 for a single filer, $8,350 is taxed at 10%, (33, 950 − 8, 350) at 15%, (82, 250 − 33, 950) at 25%,
      (171, 550 − 82, 550) at 28%, (372, 950 − 171, 550) at 33%, and (400, 000 − 372, 950) at 36%. The six rates
      are the same for all filing statuses, which can be represented in the following array:

         double[] rates = {0.10, 0.15, 0.25, 0.28, 0.33, 0.35};
      
      The brackets for each rate for all the filing statuses can be represented in a two-dimensional array as follows:

            int[][] brackets = {
               {8350, 33950, 82250, 171550, 372950}, // Single filer
               {16700, 67900, 137050, 20885, 372950}, // Married jointly or qualifying widow(er)
               {8350, 33950, 68525, 104425, 186475}, // Married separately
               {11950, 45500, 117450, 190200, 372950} // Head of household
            };



      Suppose the taxable income is $400,000 for single filers. The tax can be computed as follows:

               tax = brackets[0][0] * rates[0] +
                     (brackets[0][1] – brackets[0][0]) * rates[1] +
                     (brackets[0][2] – brackets[0][1]) * rates[2] +
                     (brackets[0][3] – brackets[0][2]) * rates[3] +
                     (brackets[0][4] – brackets[0][3]) * rates[4] +
                     (400000 – brackets[0][4]) * rates[5];

    "



    // For reference, here is Listing 3.5, ComputeTax.java:
     
       
   
                                       Listing 3.5(ComputeTax.java)
                                       "
                                          You are to write a program to compute personal income tax. Your program should prompt
                                                the user to enter the filing status and taxable income and compute the tax. 
                                                Enter 0 for single filers, 1 for married filing jointly or qualified widow(er), 
                                                2 for married filing separately, and 3 for head of household.  
                                          Your program computes the tax for the taxable income based on the filing status. The 
                                          filing status can be determined using if statements outlined as follows:

                                          if (status == 0) {
                                          // Compute tax for single filers
                                          }
                                          else if (status == 1) {
                                          // Compute tax for married filing jointly or qualifying widow(er)
                                          }
                                          else if (status == 2) {
                                          // Compute tax for married filing separately
                                          }
                                          else if (status == 3) {
                                          // Compute tax for head of household
                                          }
                                          else {
                                          // Display wrong status
                                          }

                                          CodeAnimation 3.5 gives the solution for computing taxes for single filers. The complete
                                                solution is left as an exercise.
                                          "

                                       --Written by Adrian Daniel with some autofill on VS Code--
                                      //

                                    //    import java.util.Scanner;
                                       

                                    //    public class Listing03_05 {
                                    
                                    //     public static void main(String[] args) {
                                    //     // Create a Scanner
                                    //     Scanner input = new Scanner(System.in);

                                    //     // Prompt the user to enter filing status
                                    //     System.out.println("(0-single filer, 1-married jointly or qualifying widow(er), 2-married separately, 3-head of household)");
                                    //     System.out.print("Enter the filing status: ");
                                    //     int status = input.nextInt();

                                    //     // Prompt the user to enter taxable income
                                    //     System.out.print("Enter the taxable income: ");
                                    //     double income = input.nextDouble();

                                    //     // Compute tax
                                    //     double tax = 0;

                                    //     if (status == 0) { // Compute tax for single filers
                                    //         if (income <= 8350)
                                    //             tax = income * 0.10;
                                    //         else if (income <= 33950)
                                    //             tax = 8350 * 0.10 + (income - 8350) * 0.15;
                                    //         else if (income <= 82250)
                                    //             tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (income - 33950) * 0.25;
                                    //         else if (income <= 171550)
                                    //             tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 +
                                    //             (income - 82250) * 0.28;
                                    //         else if (income <= 372950)
                                    //             tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 +
                                    //             (171550 - 82250) * 0.28 + (income - 171550) * 0.33;
                                    //         else
                                    //             tax = 8350 * 0.10 + (33950 - 8350) * 0.15 + (82250 - 33950) * 0.25 +
                                    //             (171550 - 82250) * 0.28 + (372950 - 171550) * 0.33 + (income - 372950) * 0.35;
                                    //     }

                                    //     else if (status == 1) { // Compute tax for married file jointly -- left in to show structure
                                    //         // Left as exercise
                                    //     }
                                    //     else if (status == 2) { // Compute tax for married separately -- left in to show structure
                                    //         // Left as exercise
                                    //     }
                                    //     else if (status == 3) { // Compute tax for head of household -- left in to show structure
                                    //         // Left as exercise
                                    //     }
                                    //     else {
                                    //         System.out.println("Error: invalid status");
                                    //         System.exit(1);
                                    //     }

                                    //     // Display the result
                                    //     System.out.println("Tax is " + (int)(tax * 100) / 100.0);


                                       
                                    //       //Close scanner (Not in textbook but good practice) - AED
                                    //         input.close();       
                                       
                                    //     }
                                    // } 







    
     --Written by Adrian Daniel with some autofill on VS Code--
   */



import java.util.Scanner;

public class Exercise08_12 {


   

   /** Main method */
   public static void main(String[] args) {


      // Create a Scanner to get user input
      Scanner input = new Scanner(System.in);

      // Prompt the user to enter filing status
      System.out.println("(0-single filer, 1-married jointly or qualifying widow(er), 2-married separately, 3-head of household)");
      System.out.print("Enter the filing status: ");
      int status = input.nextInt();

      // Prompt the user to enter taxable income
      System.out.print("Enter the taxable income: ");
      double income = input.nextDouble();


      
      // Create tax rates array as given in the exercise
      double[] rates = {0.10, 0.15, 0.25, 0.28, 0.33, 0.35};

      // Create tax brackets array as given in the exercise
      int[][] brackets = {
         {8350, 33950, 82250, 171550, 372950}, // Single filer
         {16700, 67900, 137050, 208850, 372950}, // Married jointly or qualifying widow(er)
         {8350, 33950, 68525, 104425, 186475}, // Married separately
         {11950, 45500, 117450, 190200, 372950} // Head of household
      };


      // Compute tax
      double tax = 0;
      if (status >= 0 && status <= 3) {
         int[] userBrackets = brackets[status];
         double remainingIncome = income;

         for (int i = userBrackets.length - 1; i >= 0; i--) {
            if (remainingIncome > userBrackets[i]) {
               tax += (remainingIncome - userBrackets[i]) * rates[i + 1];
               remainingIncome = userBrackets[i];
            }
         }
         tax += remainingIncome * rates[0];
      } else {
         System.out.println("Error: invalid status");
         System.exit(1);
      }

      // Display the result
      System.out.printf("Tax owed is: $%2.2f" ,tax); // Display tax owed formatted to 2 decimal places and only set width as 2 knowing it will display more if needed





      //Close scanner
      input.close();

   } // end of main method
  



}     