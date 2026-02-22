import java.util.Scanner;

public class Practice {

  // -----------------------------------------------------------------------
  public static boolean Com(int n) {
    if (n <= 1)
      return false;
    int count = 0;
    for (int i = 1; i <= n / 2; i++) {
      if (n % i == 0)
        count++;
    }
    count++;
    return count > 2;
  }

  // ---------------------------------------------------------------------------
  public static int GCD(int n, int m) {
    while (m != 0) {
      int rem = n % m;
      n = m;
      m = rem;
    }
    return n;
  }

  // --------------------------------------------------------------------------
  public static boolean isPrime(int n) {
    if (n <= 1)
      return false;
    for (int i = 2; i <= n / 2; i++) {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }

  // ------------------------------------------------------------------------
  public static int Fact(int n) {
    int fact = 1;
    for (int i = 1; i <= n; i++) {
      fact *= i;
    }
    return fact;
  }

  // -----------------------------------------------------------------------
  public static void MUlti_tab(int n) {
    int mul = 0;
    for (int i = 1; i <= 10; i++) {
      System.out.println(n * i);
    }

  }

  // ------------------------------------------------------------------------

  public static boolean Perfect(int n) {
    int sum = 0;
    for (int i = 1; i <= n / 2; i++) {
      if (n % i == 0)
        sum += i;
    }
    return n == sum;

  }

  // -----------------------------------------------------------------------
  public static boolean Armstrong(int n) {
    int m = n;
    int sum = 0;
    int count = 0;
    while (n > 0) {
      count++;
      n /= 10;
    }
    n = m;
    while (n > 0) {
      int digit = n % 10;
      int mul = 1;
      for (int i = 1; i <= count; i++) {
        mul *= digit;
      }
      sum += mul;
      n /= 10;
    }
    return sum == m;
  }

  public static void range(int st, int end) {
    for (int i = st; i <= end; i++) {
      if (Armstrong(i))
        System.out.print(i + " ");
    }
  }

  // -------------------------------------------------
  public static int digit_Sum(int n) {
    int sum = 0;
    do {
      sum = 0;
      while (n > 0) {
        sum = sum + (n % 10);
        n /= 10;
      }
      n = sum;
    } while (sum > 9);
    return sum;
  }

  //---------------------------------------------------------
  public static void isEven(int n){
    for(int i=1;i<=n;i++){
      if(i%2==0) System.out.print(i+" ");
    }
  }

  //---------------------------------------------------------
  public static void isOdd(int n){
    for(int i=1;i<=n;i++){
      if(i%2==0) continue;
      System.out.print(i+" ");
      //if(i%2!=0) System.out.print(i+" ");
      //if(i%2==1) System.out.print(i+" ");
    }
  }

  //--------------------------------------------------------

  public static boolean isAutomorphic(int n){
    int sq = n*n;
    int s = n;
    int i = 1;
    while(n>0){
      i = i*10;
      n/=10;
    }
    return (s==sq%i);
  }
  public static void range_Auto(int n,int m){
    for(int i=n;i<=m;i++){
      if(isAutomorphic(i)) System.out.print(i+" ");
    }
  }
  //-----------------------------------------------

  public static boolean isPerfect(int n){
    int sum = 0;
    for(int i=1;i<=n/2;i++){
      if(n%i==0) sum+=i;
    }
    return (sum==n);
  }
  public static void range_Per(int n,int m){
    for(int i=n;i<=m;i++){
      if(isPerfect(i)) System.out.print(i+" ");
    }
  }

//------------------------------------------------------

public static boolean isStrong(int n){
   int m = n;
   int sum = 0;
   while(n>0){
    int digit = n%10;
    int fact = 1;
    for(int i=1;i<=digit;i++){
      fact *=i;
    }
    sum+=fact;
    n/=10;
   }
   return sum==m;
}

public static void range_Strong(int n,int m){
  for(int i=n;i<=m;i++){
    if(isStrong(i)) System.out.print(i+" ");
  }
}

//--------------------------------------------------------

public static void Dec_to_Bin(int n){
  String s = "";
  while(n>0){
    int d = n%2;
    s = d+s;
    n/=2;
  }
  System.out.println(s);
}

//---------------------------------------------------------------

public static void Bin_to_Dec(int n){
  int sum = 0;
  int s = 1;
  while(n>0){
    int d = n%10;
    sum = sum+(d*s);
    n/=10;
    s*=2;
  }
  System.out.print(sum);
}

//---------------------------------------------------------------

public static int lcm(int n,int m){
  int p = n>m?n:m;
  int s = p;
  while(true){
    if(p%n==0 && p%m==0) return p;
    p+=s;
  }
}
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    System.out.println(lcm(n, m));
  }
}
