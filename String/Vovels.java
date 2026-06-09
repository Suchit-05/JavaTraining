package String;

//remove vovels from a string
public class Vovels {
    public static void main(String args[]){
        String str = "shlok";
        for (int i=0; i<str.length(); i++){
            char c = str.charAt(i);
            if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u'){
                System.out.print(c);
            }
        }
    }
}
