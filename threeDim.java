import java.util.Scanner;
public class threeDim {
    public static void main(String[] args) {
   int[][][] threeDim = new int[2][2][2];
   int count = 0;
   int total = 0;
   String answer;
   Scanner sc = new Scanner(System.in);

   do { 
   System.out.println("Enter the values for 3D Array");
   
   for (int L = 0; L < threeDim.length; L++) {
    System.out.println("");
    System.out.println("Layer[" + L + "]: " + (L + 1));
    System.out.println("");
    for (int R = 0; R < threeDim[L].length; R++) {
        for (int C = 0; C < threeDim[L][R].length; C++) {
            System.out.print("Elements[" + L + "][" + R + "][" + C + "]: ");
            threeDim[L][R][C] = sc.nextInt();
            if (threeDim[L][R][C] == threeDim[L][R][C]) {
                count++;
               total = total + threeDim[L][R][C];
            }
        }
    }
   }
    System.out.println("");
    System.out.println("Array has " + count + " number of Elements");
    System.out.println("The total is... " + total);
    System.out.println("");
    System.out.print("Do you want to try again? [Y/N] = ");
    sc.nextLine();
    answer = sc.nextLine();

   } while (answer.equalsIgnoreCase("Y"));
   System.out.println("Program Ended.");
}
    }

