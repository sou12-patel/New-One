class a {
    public static void m1() {
        System.out.println("m1()-A");
    }
}

class b extends a {
    public static void m1() {
        System.out.println("m1()-B");
    }
}

public class MethodHiding {
    public static void main(String[] args) {
        a.m1();

        b.m1();

    }

}