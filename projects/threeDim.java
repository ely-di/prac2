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



Possible Output:

Enter the values for 3D Array

Layer[0]: 1

Elements[0][0][0]: 1
Elements[0][0][1]: 2
Elements[0][1][0]: 3
Elements[0][1][1]: 4

Layer[1]: 2

Elements[1][0][0]: 5
Elements[1][0][1]: 6
Elements[1][1][0]: 7
Elements[1][1][1]: 8

Array has 8 number of Elements
The total is... 36

Do you want to try again? [Y/N] = y
Enter the values for 3D Array

Layer[0]: 1

Elements[0][0][0]: 9
Elements[0][0][1]: 10
Elements[0][1][0]: 11
Elements[0][1][1]: 12

Layer[1]: 2

Elements[1][0][0]: 13
Elements[1][0][1]: 14
Elements[1][1][0]: 15
Elements[1][1][1]: 16

Array has 16 number of Elements
The total is... 136

Do you want to try again? [Y/N] = n
Program Ended.

[Program finished]
