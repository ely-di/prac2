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
      
                        for (int I = 0; I < 3; I++) {
                            diagonalSum += twoDim[I][I];
                            diagonalSum1 += twoDim[I][2 - I];
                        }
                        System.out.println();
                        System.out.println("Diagonal Sum: " + diagonalSum);
                        System.out.println("Diagonal 1 Sum: " +diagonalSum1);
                    }
                }


Possible Output

Input 9 Elements:
1
2
3
4
5
6
7
8
9

Here are the Numbers and the required outputs:
===============================================

                        Row Sum:
     1     2     3              6


     4     5     6              15


     7     8     9              24


Column Sum:  12 15 18
Diagonal Sum: 15
Diagonal 1 Sum: 15

[Program finished]
            
