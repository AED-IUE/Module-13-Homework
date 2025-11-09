 /* This program displays the solution to the following exercise:
       
   
    Listing 8.5 ( Weather.java )
    "8.8.1 Case Study: Daily Temperature and Humidity
      Suppose a meteorology station records the temperature and humidity every hour of every
         day, and stores the data for the past 10 days in a text file named Weather.txt
         (see   liveexample.pearsoncmg.com/data/Weather.txt   ). Each line of the file consists of four numbers that
         indicate the day, hour, temperature, and humidity. The contents of the file may look like
         those in (a).

      Your task is to write a program that calculates the average daily temperature and humidity
         for the 10 days. You can use the input redirection to read the file and store the data in a
         three-dimensional array named data. The first index of data ranges from 0 to 9 and
         represents 10 days, the second index ranges from 0 to 23 and represents 24 hours, and the
         third index ranges from 0 to 1 and represents temperature and humidity[.]

      Note the days are numbered from 1 to 10 and the hours from 1 to 24 in the file. Because
         the array index starts from 0, data[0][0][0] stores the temperature in day 1 at hour 1
         and data[9][23][1] stores the humidity in day 10 at hour 24.

    "

     --Written by Adrian Daniel with some autofill on VS Code--
   */

         
   
   
   
   import java.util.Scanner;
  
   public class Listing08_05 {

      public static void main(String[] args) {
         final int NUMBER_OF_DAYS = 10;
         final int NUMBER_OF_HOURS = 24;
         double[][][] data = new double[NUMBER_OF_DAYS][NUMBER_OF_HOURS][2];

         Scanner input = new Scanner(System.in);
         // Read input using input redirection from a file
         for (int k = 0; k < NUMBER_OF_DAYS *NUMBER_OF_HOURS; k++) {
            int day = input.nextInt();
            int hour = input.nextInt();
            double temperature = input.nextDouble();
            double humidity = input.nextDouble();
            data[day - 1][hour - 1][0] = temperature;
            data[day - 1][hour - 1][1] = humidity;
         }

         // Find average daily temperature and humidity
         for (int i = 0; i < NUMBER_OF_DAYS; i++) {
            double dailyTemperatureTotal = 0, dailyHumidityTotal = 0;
            for (int j = 0; j < NUMBER_OF_HOURS; j++) {
               dailyTemperatureTotal += data[i][j][0];
               dailyHumidityTotal += data[i][j][1];
            }


            //Display result
            System.out.println("Day " + (i + 1) + "'s average temperature is " +
               (dailyTemperatureTotal / NUMBER_OF_HOURS));
            System.out.println("Day " + (i + 1) + "'s average humidity is " +
               (dailyHumidityTotal / NUMBER_OF_HOURS));

         }
      

   }

}     