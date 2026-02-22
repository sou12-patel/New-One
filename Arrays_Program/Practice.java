package Arrays_Program;
class Practice{
public static void main(String[] args) {
    int [][]a = {{4,5,6},{9,8,7},{3,1,2}};
    int max1 = Integer.MIN_VALUE;
    int max2 = Integer.MIN_VALUE;
    for(int i=0;i<a.length;i++){
        for(int j=0;j<a[i].length;j++){
            if(a[i][j]>max1){
                max2 = max1;
                max1 = a[i][j];
            }
        }
        System.out.println(max1);
        System.out.println(max2);
    }
}
}