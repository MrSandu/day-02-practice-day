import java.util.Scanner;

public class str {
     public static void main(String[] args) {

   
     Scanner sc = new Scanner(System.in);
      System.out.print("Enter your string: ");
        String str = sc.nextLine();
       System.out.println("string is: "+str); 
       int len=str.length();
      
        String up=str.toUpperCase();
        String lc=str.toLowerCase();
        String rep=str.replace('s','m');
        String str1 = str.substring(0, 1).toUpperCase() + str.substring(1);
  System.out.println("lenght of string : "+len);
  System.out.println("string in upper case :"+up);
  System.out.println("unit case :"+str1);
  System.out.println("sting in lowercase :"+lc);
  System.out.println("replace string :"+rep);
   
       }
      
}

