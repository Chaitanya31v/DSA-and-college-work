import java.util.Scanner;

public class num_to_binary {
   public num_to_binary() {
   }

   public static void main(String[] var0) {
      Scanner var1 = new Scanner(System.in);
      int[] var2 = new int[4];
      int var3 = var1.nextInt();

      for(int var4 = 0; var3 != 0; ++var4) {
         var2[0] += var3 % 2;
      }
   }
}


