 /* This program displays the solution to the following exercise:
       
   
    Exercise 08.03 ( Sort students on grades )
    "Rewrite [Listing] 8.2, GradeExam.java, to display the students in increasing order of the number of correct answers.
    

    "

    I'll only make a few mods to the original code to store the correct counts in a 2D array and sort it with a new method.

    
     --Written by Adrian Daniel with some autofill on VS Code--
   */




public class Exercise08_03 {
  

   /** Main method */
      public static void main(String[] args) {
         // Students' answers to the questions
         char[][] answers = {
              {'A', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
              {'D', 'B', 'A', 'B', 'C', 'A', 'E', 'E', 'A', 'D'},
              {'E', 'D', 'D', 'A', 'C', 'B', 'E', 'E', 'A', 'D'},
              {'C', 'B', 'A', 'E', 'D', 'C', 'E', 'E', 'A', 'D'},
              {'A', 'B', 'D', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
              {'B', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
              {'B', 'B', 'A', 'C', 'C', 'D', 'E', 'E', 'A', 'D'},
              {'E', 'B', 'E', 'C', 'C', 'D', 'E', 'E', 'A', 'D'}};

         // Create an array to hold correct counts for each student
         int[][] studentCorrectCounts = new int[answers.length][2];


         // Key to the questions
         char[] keys = {'D', 'B', 'D', 'C', 'C', 'D', 'A', 'E', 'A', 'D'};


         // Grade all answers
         for (int i = 0; i < answers.length; i++) {
            // Grade one student
            int correctCount = 0;
            for (int j = 0; j < answers[i].length; j++) {
               if (answers[i][j] == keys[j])
                  correctCount++;
               studentCorrectCounts[i][0] = i; // Store student index
               studentCorrectCounts[i][1] = correctCount; // Store correct count
            }
         }



         // Display sorted students based on correct counts
         sortStudents(studentCorrectCounts);

      
      }






      /** Method to sort students based on correct counts */
      public static void sortStudents(int[][] studentCorrectCounts) {


         // Sort
         for (int i = 0; i < studentCorrectCounts.length - 1; i++) {
            for (int j = 0; j < studentCorrectCounts.length - i - 1; j++) {
               if (studentCorrectCounts[j][1] > studentCorrectCounts[j + 1][1]) {
                  // Swap if out of order
                  int[] temp = studentCorrectCounts[j];
                  studentCorrectCounts[j] = studentCorrectCounts[j + 1];
                  studentCorrectCounts[j + 1] = temp;
               }
            }
         }

         
         // Display sorted results
         for (int i = 0; i < studentCorrectCounts.length; i++) {
            System.out.println("Student " + studentCorrectCounts[i][0] + "'s correct count is " + studentCorrectCounts[i][1]);
         }


      } // end of sortStudents method

   


}     