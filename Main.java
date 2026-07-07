
// public class Main {
//     public static void main(String[] args) {
//         System.out.println("Java is successfully configured!");
//     }
// }
import java.util.Scanner;
public class Main{
    public static void main (String[] args){
        Scanner sc= new Scanner(System.in);
       String a=sc.nextLine();
       String b=a.toUpperCase();
       String c=a.toLowerCase();
       String toFind=sc.nextLine();
       int c2=a.indexOf(toFind);
       System.out.println(b);
       System.out.println(c);
       System.out.println(c2);
    }
}