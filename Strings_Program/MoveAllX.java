package Strings_Program;

// Move all the (x) in String at the end

public class MoveAllX {
    public static void moveX(String s,int ind,StringBuilder sb,int count){
        if(ind==s.length()){
            for(int i=0;i<count;i++){
                sb.append('x');
            }
            System.out.print(sb);
            return;
        }
        if(s.charAt(ind)=='x'){
            count++;
            moveX(s, ind+1, sb, count);
        }else{
           sb.append(s.charAt(ind));
           moveX(s, ind+1, sb, count);
        }
    }
    public static void main(String [] args){
       String s = "abxxc";
       moveX(s, 0,new StringBuilder(), 0);
    }
    
}
