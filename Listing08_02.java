 /* This program displays the solution to the following exercise:
       
   
    Listing 8.2 ( GradeExam.java )
    "The problem is to write a program that will grade multiple-choice tests. Suppose you need to
         write a program that grades multiple-choice tests. Assume there are eight students and ten
         questions, and the answers are stored in a two-dimensional array. Each row records a
         student’s answers to the questions, as shown in [the book on page 614]. Your program grades
         the test and displays the result. It compares each student’s answers with the key, counts
         the number of correct answers, and displays it.

    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

      


  
   public class Listing08_02 {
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

         // Key to the questions
         char[] keys = {'D', 'B', 'D', 'C', 'C', 'D', 'A', 'E', 'A', 'D'};

         // Grade all answers
         for (int i = 0; i < answers.length; i++) {
            // Grade one student
            int correctCount = 0;
            for (int j = 0; j < answers[i].length; j++) {
               if (answers[i][j] == keys[j])
                  correctCount++;
            }

            System.out.println("Student " + i + "'s correct count is " + correctCount);
         }
      
      }



}   