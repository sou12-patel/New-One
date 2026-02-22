import java.util.Scanner;

public class Strings {
    
    public static void rev(String s,int i){
       /*  if(i==0){
        System.out.print(s.charAt(i));
        return ;
        }*/
       if(i<0) return;
        System.out.print(s.charAt(i));
        rev(s, i-1);
    }
    public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        //s.nextLine();
        String st = s.nextLine();
        
        rev(st,st.length()-1);
    
    }
}
