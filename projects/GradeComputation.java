import java.util.Scanner;
public class GradeComputation {
    
    // getAverage method to compute the average of three grades
    public static double getAverage(double gr1, double gr2, double gr3) {
        double ave = (gr1 + gr2 + gr3) / 3;
        return ave;
    } 
    // getRemarks method to determine if the student passed or failed based on the average
    public static String getRemarks(double ave) {
        if (ave >= 60) {
            return "Passed";
        } else {
            return "Failed";
        } 
    }

    // displayGrade method to display the computed grade information
    public static void displayGrade(double tempAve) {
        double a = tempAve;
        String remarks = getRemarks(a);
        String f = getEquiv(a);
        System.out.println("Average is " + a);
        System.out.println("Equivalent Grade is " + f);
        System.out.println("Remarks is " + remarks);
        
    }
    
   // getEquiv method to determine the equivalent letter grade based on the average
    public static String getEquiv(double grade) {
        if (grade >= 90) {
            return "A";
        } else if (grade >= 83 && grade <= 89) {
            return "B";
        } else if (grade >= 75 && grade <= 82) {
            return "C";
        } else if (grade >= 60 && grade <= 74) {
            return "D";
        } else {
            return "F";
        }
    }

    // studentInfo method to display the student's information
    public static void studentInfo(int studentNumber,String name, String course, String yearLevel) {
        int e = studentNumber;
        String b = name;
        String c = course;
        String d = yearLevel;
        System.out.println("Student Number: " + e);
        System.out.println("Student Name: " + b);
        System.out.println("Course: " + c);
        System.out.println("Year Level: " + d);
    }
     // main method to execute the program
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println();
        System.out.print("Enter Student Number: ");
        int studentNumber = sc.nextInt();
        System.out.print("Enter Student Name: ");
        String name = sc.next();
        System.out.print("Enter Course: ");
        String course = sc.next();
        System.out.print("Enter Year Level: ");
        String yearLevel = sc.next();
        System.out.println();
        
        System.out.println("-----------------------------------------------");
        studentInfo(studentNumber, name, course, yearLevel);
        System.out.println("-----------------------------------------------");   
        System.out.println("-----------------------------------------------");
        
        System.out.print("Enter Grade 1: ");
        double grade1 = sc.nextDouble();
        System.out.print("Enter Grade 2: ");
        double grade2 = sc.nextDouble();
        System.out.print("Enter Grade 3: ");
        double grade3 = sc.nextDouble();
        double grade = getAverage(grade1, grade2, grade3);

        System.out.println("-----------------------------------------------");
        System.out.println();
        System.out.println("-----------------------------------------------");
        displayGrade(grade);
        System.out.println("-----------------------------------------------");
      
      sc.close();  
    }
     
}


Possible Output:

Enter Student Number: 101011
Enter Student Name: Ely
Enter Course: BSIT
Enter Year Level: 1

-----------------------------------------------
Student Number: 101011
Student Name: Ely
Course: BSIT
Year Level: 1
-----------------------------------------------
-----------------------------------------------
Enter Grade 1: 99
Enter Grade 2: 95
Enter Grade 3: 85
-----------------------------------------------

-----------------------------------------------
Average is 93.0
Equivalent Grade is A
Remarks is Passed
-----------------------------------------------

[Program finished]
