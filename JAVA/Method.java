import java.util.*;
//public class Method{
    /*public static void calculatesum(){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("sum is :"+sum);
}
    public static void main(String args[]){
        calculatesum();
  }*/
// by parameter 
/*public static void calculatesum(int num1, int num2) { // parameter jo function ki parmeter m likhte h unhe parameter or formal parameter bolte hai h
        int sum = num1 + num2;
        System.out.println("sum is :"+sum);
}
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        calculatesum(a,b); /// jo valiue pass krte hai h function ke undr unhe actual parameter ya argument bolte h 
  }*/ 


  //SWAP:
//     public static void main(String args[]){
//         //swap - values change 
//         int a= 5;
//         int b = 10;
//     // swap 
//     int temp = a;
//     a=b;
//     b=temp;
//     System.out.println("a="+a);
//     System.out.println("b="+b);
//     }
// }
//} 

// Product of A & B;
// public class Method{
//     public static int multiply(int a, int b){
//         int product = a*b;
//         return product;
//     }
//     public static void main (String args[]){
//         int a =3;
//         int b =5;
//         int prod = multiply(a,b);
//         System.out.println("a * b =" +prod);
//     }
// }


/// FACTORIAL OF A NUMBER N:
public class Method{
    // public static int factorial(int n ){
    //     int f =1;
    //     for(int i =1; i<=n;i++){
    //         f = f * i;
    //     }
    //     return f ;
    //  }
    //  public static void main(String args[]){
    // //     int n = 4;
    // //    int fact = factorial(n);
    // //    System.out.println("fact = "+fact);
    //               //OR
    // System.out.println(factorial(4));
    //      }

 /// find binomial Cofficient of a number :
//    public static int factorial(int n ){    
//         int f =1;
//         for(int i =1; i<=n;i++){
//            f = f * i;
//        }
//         return f ;
//      }
//      public static int binCoeff(int n , int r){
//         int fact_n = factorial(n);
//         int fact_r = factorial(r);
//         int fact_nmr = factorial(n-r);

//         int binCoeff = fact_n / (fact_r * fact_nmr);
//         return binCoeff;
//      }
//      public static void main(String args[]){
//         System.out.println(binCoeff(5,2));
//      }

/// FUNCTION OVERLOADING :
// public static int sum(int a ,int b ){
//     return a+b;
// }
// public static int sum(int a, int b,int c){
//     return a+b+c ;
// }
// public static void main(String args[]){
//     System.out.println(sum(3,5));
//     System.out.println(sum(3,5,2));
// }

// CHECK IF A NUMBER IS PRIME OR NOT :
public static boolean isPrime(int n) {
    boolean isPrime = true;
    for(int i =2;i<=n-1;i++){
        if(n%i==0){//completely dividing
            isPrime = false;
            break;
        }
    }

    return isPrime;
}
public static void main(String[] args) {
    System.out.println(isPrime(5));
}
}