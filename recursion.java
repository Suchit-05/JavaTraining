

public class recursion {
    static int sum (int n){
        if (n > 0) {
        return n + sum(n-1);
        }
        else {
            return 0;
        }

    }

    static int power(int base, int exp){
        if (exp > 0){
            return base * power(base, exp-1);
        } else {
            return 1;
        }
    }



    //4312 
    // 2 + 1 + 3 + 4 = 10
    //4312/10 = 431/10 = 43/10 = 4/10 = 0

    static int total (int i){
        if (i>0){
            return i%10 + total(i/10);
        } else {
            return 0;
        }
    }

    // 432
    // 1 + 432/10 = 2 + 43/10 = 3 + 4/10 = 4 + 0
    static int count(int i){
        if (i==0){
            return 0;
        } else {            
            return 1 + count(i/10);
        }
    }

    static int reverse(int i,int rev){
        if(i==0){
            return rev;
        }
        else {
            return i%10 + reverse(i/10, rev*10); 
        }
        }
        
    
    

    public static void main(String[] args) {
        int base = 2;
        int exp = 3;
        System.out.println(sum(5));
        System.out.println(power(base, exp));
        System.out.println(total(123));
       
        System.out.println(count(524));
    }
}
