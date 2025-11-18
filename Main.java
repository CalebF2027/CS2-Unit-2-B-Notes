public class Main {
   public static void main(String []args) {

      // WHILE loops repeat instructions in the loop body
      // as long as a certain CONDITION is TRUE

      // COUNTER-CONTROLLED while loop
      // STEP #1: Initialize control variable
      int count = 2;
      // STEP #2: Test a condition
      while ( count <= 10 ) {
         // Loop body executes while (count <= 10) is TRUE
         System.out.println( count );
         // (STEP #3): Change the variable
         // (do this after the statements you want to repeat)
         count++;
      }

      // FOR LOOPS: when you know HOW MANY TIMES to iterate
      // for (initialized, test conditions change)
      for (int i = 5; i <= 27; i++) {
         System.out.println(i);
      }
      // Modify the CHANGE step to SKIP certain numbers
      for (int i = 0; i <= 10; i+= 2 ) {
         System.out.println(i);
      }
      // Watch your INITIAL VALUES and your OPERATION
      for ( int i = 0; i < 12; i+= 2) {
         System.out.println(i);
      }
      // this loop did the SAME THING as the one above it!

      // DECREMENTING for loops are like counting backwards
      for ( int i = 10; i > 0; i-- ) {
         System.out.println(i);
         // Print a special message when i is 1
         if ( i == 1 ) {
            System.out.println("Blast off!");
         }
      }


      
   } // END MAIN METHOD
} // END CLASS
