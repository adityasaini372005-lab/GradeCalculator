
import java.util.Scanner;

class GradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

         System.out.print("Enter marks for Subject 1: ");
        double sub1 = sc.nextDouble();

        System.out.print("Enter marks for Subject 2: ");
        double sub2 = sc.nextDouble();

        System.out.print("Enter marks for Subject 3: ");
        double sub3 = sc.nextDouble();

        System.out.print("Enter marks for Subject 4: ");
        double sub4 = sc.nextDouble();

        System.out.print("Enter marks for Subject 5: ");
        double sub5 = sc.nextDouble();

        double total= sub1+sub2+sub3+sub4+sub5;
        double average= total/5;

        String grade;
        if(average >90){
            grade="Ex";
        }else if (average > 80) {
            grade = "A";
        } else if (average > 60) {
            grade = "B";
        } else if (average >= 40) {
            grade = "C";
        } else {
            grade = "F";
        }
        System.out.println("Total Marks: " + total + " / 500");
        System.out.println("Average: " + average + "%");
        System.out.println("Grade: " + grade);

    }
}