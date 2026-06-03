import java.util.Scanner;

public class Intro {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    // System.out.println("Enter radius");
    // int num = sc.nextInt();

    // System.out.println("area = " + 3.14 *num * num);

    // System.out.println("Enter name");
    // String name = sc.next();
    
    // System.out.println("name = " + name);

    // System.out.println("Enter marks of 3 subjects");
    // int sub1 = sc.nextInt();
    // int sub2 = sc.nextInt();
    // int sub3 = sc.nextInt();

    // System.out.println("Percentage: " + (sub1 + sub2 + sub3)/150.0 * 100);

// System.out.println("Enter 2 numbers");
// int a;
// a =sc.nextInt();
// System.out.println("a="+a);
// int b;
// b =sc.nextInt();
// System.out.println("b="+b);
// int c = a;
// a=b;
// System.out.println("swapped a: "+ a);
// b=c;
// System.out.println("swapped b: "+ b);

// a=a+b;
// b=a-b;
// a=a-b;
// System.out.println("swapped a: "+ a);
// System.out.println("swapped b: "+ b);  


// int unit = sc.nextInt();
// int bill;
// if(unit <= 100){
//     bill = unit * 1;
// }
// else if(unit > 100 && unit <= 200){
//     bill = 100 * 1 + (unit - 100) * 2;
// }
// else {
//     bill = unit * 3;
// }
// System.out.println("Electricity bill: " + bill);


char symbol = sc.next().charAt(0);

if (symbol == 'c'){
double temp = sc.nextDouble();
double c = (temp - 32) * 5/9;
System.out.println("Temperature in celsius: " + c);
}
else if (symbol == 'f'){
double temp = sc.nextDouble();
double f = (temp * 9/5) + 32;   
System.out.println("Temperature in fahrenheit: " + f);
}



sc.close();
 }
}