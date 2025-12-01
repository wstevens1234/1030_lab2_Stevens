import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
      
      boolean[] chptList = new boolean[16]; // Valid chapters 1-15
      int includeChpt;
      int i;
      
      // Get the chapter selections
      for (i = 1; i <= 15; ++i) {
         includeChpt = scnr.nextInt(); 
         chptList[i] = (includeChpt == 1);
      }
      
      boolean anySelected = false; 

      i = 1; 
      while (i <= 15) {
         if (!chptList[i]) {
            i++;
         }
         else {
            anySelected = true; 
            int start = i;
            int end = i; 

            // extend through consecutive chapters
            while (end + 1 <= 15 && chptList[end + 1]) {
               end++;
            }

            int len = end - start + 1; 

            if (len >= 3) {
               System.out.print(start + "-" + end + " ");
            }
            else if (len == 2) {
               System.out.print(start + " " + end + " ");
            }
            else { 
               System.out.print(start + " ");
            }

            i = end + 1;  // move past this segment
         }
      }

      if (!anySelected) {
         System.out.print("None ");
      }
      System.out.println();
   }
}
