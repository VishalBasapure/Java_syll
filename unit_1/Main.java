
import java.util.Scanner;

class Main{
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        String str= sc.nextLine();
        int i=0;
        while(i<str.length()-1){
            if (str.charAt(i)!=str.charAt(i+1)){
                i++;
                if (i<str.length()-1 && str.charAt(i)!=str.charAt(i+1)){
                    System.out.println(str.charAt(i));
                    break;
                }
                if(i==str.length()-1){
                    System.out.println(str.charAt(i));
                    break;
                }
            }
            else{
                i++;
            }
        }

    }
}