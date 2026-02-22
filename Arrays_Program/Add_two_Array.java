package Arrays_Program;

import java.util.Arrays;

class Add_two_Array {
    public static void main(String[] args) {
        int[] a = { 1, 2, 3, 7, 8, 9,12};
        int[] b = { 1, 2, 3, 4, 5, 11 };
        if (a.length < b.length) {
            for (int i = 0; i < a.length; i++)
                b[i] = b[i] + a[i];
        } else {
            for (int i = 0; i < b.length; i++)
                a[i] = a[i] + b[i];
        }
        if (a.length < b.length)
            System.out.print(Arrays.toString(b));
        else
            System.out.print(Arrays.toString(a));
    }
}
