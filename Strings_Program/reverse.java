package Strings_Program;

import java.util.Scanner;

public class reverse {

    public static void rev(String s,int ind){
        if(ind<0) return;
        System.out.print(s.charAt(ind));
        rev(s, ind-1);
    }
    public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       String s = sc.nextLine();
       rev(s,s.length()-1);
    }
}
