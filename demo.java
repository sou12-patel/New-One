

class demo{
    int i;
    int j;
    public demo(int i,int j){
        this.i = i;
        this.j = j;
    }
    public demo(demo a){
       this.i = a.i;
       this.j = a.j;
        }
    
public static void main(String [] args){
   demo d = new demo(10,20);
   demo d1 = new demo(d);
   System.out.println(d.i+" "+d.j);
   System.out.println(d1.i+" "+d1.j);
   System.out.println(10+30);
}
}