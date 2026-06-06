
import java.util.Scanner;
//print even numbers from 1 to n

public static void main(String[] args) {
    // int arr[] = {1,2,3,4,5};
    // int arr2[] = new int[5];
    // arr2[0] = 1;
    // arr2[1] = 2;
    // arr2[2] = 3;
    // arr2[3] = 4;
    // arr2[4] = 5;

    // System.out.println(arr[1]);

    // System.out.println(Arrays.toString(arr2));
    // for (int i = 0; i < arr.length; i++) {
    //     if (arr[i] % 2 == 0) {
    //         System.out.println(arr[i]);
    //     }
    // }

    Scanner sc = new Scanner(System.in);
    // int sub[] = new int[3];
    // System.out.println("Enter the marks of each sub: ");
    // for (int i = 0; i < sub.length; i++) {
    //     sub[i] = sc.nextInt();
    // }

    // int sum = 0;
    // for(int i=0; i<sub.length; i++){
    //     sum += sub[i];
    // }
    // System.out.println("sum: " + sum);
    // System.out.println("average: " + (sum/sub.length));

    // int max = sub[0];
    // for(int i=1; i<sub.length; i++){
    //     if(sub[i] > max){
    //         max = sub[i];
    //     }
    // }
    // System.out.println("max: " + max);  

    // int min = sub[0];
    // for(int i=1; i<sub.length; i++){
    //     if(sub[i] < min){
    //         min = sub[i];
    //     }
    // }
    // System.out.println("min: " + min);

    
    
    //remove duplicates from an array
    int dub[] = {1,2,3,4,5,1,2,3};
    int temp[] = new int[dub.length];
    int j = 0;
    for(int i=0; i<dub.length-1; i++){
        if(dub[i] != dub[i+1]){
            temp[j++] = dub[i];
        }
    }
    temp[j++] = dub[dub.length-1];
    for(int i=0; i<j; i++){
        System.out.print(temp[i] + " ");
    }

sc.close();
}