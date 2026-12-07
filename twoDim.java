import java.util.Scanner;
public class twoDim {
    public static void main(String[] args) {
        System.out.println("Input 9 Elements:");
        int[][] twoDim = new int[3][3];
        Scanner sc = new Scanner(System.in);
        for (int R = 0; R < twoDim.length; R++) {
            for (int C = 0; C < twoDim[R].length; C++) {
                twoDim[R][C] = sc.nextInt();
                }
            }
            System.out.println("");
        System.out.println("Here are the Numbers and the required outputs:");
        System.out.println("===============================================");
        System.out.println("");

        System.out.println("\t" + "\t" + "\t" + "Row Sum:");
        for (int R = 0; R < twoDim.length; R++) {
          int rowSum = 0;
        for (int C = 0; C < twoDim[R].length; C++) { 
            rowSum = rowSum + twoDim[R][C];
       System.out.printf("%6d", twoDim[R][C]);

    }
       System.out.println("\t \t" + rowSum);
      System.out.println("\n");
}
System.out.print("Column Sum: ");
      for (int R = 0; R < twoDim.length; R++) {
         int colSum = 0; 
        for (int C = 0; C < twoDim[R].length; C++) {
           colSum = colSum + twoDim[C][R];
        }
        System.out.printf(" " + colSum);
      }
      
      int diagonalSum = 0, diagonalSum1 = 0;
      //for (int R = 0; R < twoDim.length; R++) {
           // for (int C = 0; C < twoDim[R].length; C++) {
               // if (R ==C ) { 
                  //  diagonalSum = diagonalSum + twoDim[R][C];
                   // if ((R + C) == (twoDim.length - 1)) {
                        //diagonalSum1 = diagonalSum1 + twoDim[R][C];
                        for (int I = 0; I < 3; I++) {
                            diagonalSum += twoDim[I][I];
                            diagonalSum1 += twoDim[I][2 - I];
                        }
                        System.out.println();
                        System.out.println("Diagonal Sum: " + diagonalSum);
                        System.out.println("Diagonal 1 Sum: " +diagonalSum1);
                    }
                }
            