import java.util.Scanner;
public class funcction3 {


    static int sum(int maths, int science, int english, int history, int geography) {
        int total = maths + science + english + history + geography;
        System.out.println("total marks: " + total);
        return total;
    }

    static double percentage(int total1) {
          double percentage = (total1 / 500.0) * 100;
         System.out.println("percentage: " + percentage);
         return percentage;
    }
    
    static char grade(double percentage) {
        if (percentage >= 90) {
            return 'A';
        } else if (percentage >= 80) {
            return 'B';
        } else if (percentage >= 70) {
            return 'C';
        } else if (percentage >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //marks of 5 subjects and percentage and grade using functions
        System.out.println("enter marks of 5 subjects");
        int maths = sc.nextInt();
        int science = sc.nextInt();
        int english = sc.nextInt();
        int history = sc.nextInt();
        int geography = sc.nextInt();

        
        System.out.println("grade: " + grade(percentage(sum(maths, science, english, history, geography))));
    sc.close();
    }

}
