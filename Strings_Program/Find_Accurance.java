package Strings_Program;

import java.util.Scanner;

// using recursion find the first and last accurence

public class Find_Accurance {
    public static int fir = -1;
    public static int last = -1;

    public static String FindAccu(String s,int ind,char c){
            if(ind == s.length()){
                
                return fir +" "+last;
            }
            if(s.charAt(ind)== c){
                if(fir == -1){
                    fir = ind;
                }else{
                    last = ind;
                }
            }
           return FindAccu(s, ind+1, c);
    }
    public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         String s1 = sc.nextLine();
         String s2 = FindAccu(s1,0,s1.charAt(0));
         System.out.println(s2);
    }
    
}
