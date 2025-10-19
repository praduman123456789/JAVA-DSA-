// public class Loop {
//     public static void main(String args[]){
//         int counter = 0;
//         while(counter<50){
//             System.out.println("hello world");
//             counter++;
//         }

//         System.out.println("print hello world 50 x");
//     }
    
// } 

 /// Print number from 1 to 10:
// import java.util.*;
// public class Loop {
//     public static void main(String args[]){
//         int counter = 1;
//         while(counter<=10){
//             System.out.println(counter);
//             counter++;
//         }

//     }
    
// } 

// Print number from 1 to n :
// import java.util.*;
// public class Loop {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int counter = 1;
//         while(counter<=n){
//             System.out.println(counter);
//             counter++;
//         }

//     }
    
// } 

 
   

//Print sum of first n natural number
// import java.util.*;
// public class Loop {
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int sum = 0;
//         int i = 1;
//         while(i<=n){
//            sum = sum +i ;
//           i++;
//         }
//      System.out.println(sum);
//     }
    
// } 

////  FOR LOOP //////// :


// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//         for(int i=0;i<=10;i++){
//             System.out.println("Hello world");
//         }
//     }
// }


//// Print Square pattern ///
// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//         for(int line=1;line<=4;line++){
//             System.out.println("****");
//         }
        
//     }
// }

///Print REVERSE OF A NUMBER:
// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         while(n>0){
//            int lastdigit = n % 10;

//            System.out.print(lastdigit);
//            n=n/10; // n/=10
//        } 
//        System.out.println();
//     }
// }

/// REVERSE OF A GIVEN NUMBER:
// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//     int n = 10899 ;
//     int rev = 0 ;
//   while(n > 0){
//            int lastdigit = n % 10; 
//            n = n/10;
//            rev = (rev*10) + lastdigit ;
//            } 
//     System.out.println(rev);
    
//     } 
// }


/// DO while loop:

// public class Loop {
//     public static void main(String args[]){
//         int counter = 0;
//         do{
//              System.out.println("hello world");
//             counter++;
//        }while(counter<50);

        
//     }
    
//  } 

/// Break Statement /
// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
    
//     do{
//         System.out.print("enter your number : ");
//         int n = sc.nextInt();
//         if(n % 10 ==0){
//             break ;
//         }
//         System.out.println(n);
//     }while(true);

//     }
//}


/// Continue statement
// import java.util.*;
// public class Loop{
//     public static void main(String args[]){
//     Scanner sc = new Scanner(System.in);
    
//     do{
//         System.out.print("enter your number : ");
//         int n = sc.nextInt();
//         if(n % 10 ==0){
//           continue;
//         }
//         System.out.println(n);
//     }while(true);

//     }
// }

//// Check if a number is prime or not 
/*import java.util.*;
public class Loop{
    public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    if(n == 2){
        System.out.println("n is prime");
    }else{
    boolean isPrime= true;
    for(int i =2 ; i<=n-1 ; i++){
        if(n % i  ==0){
            isPrime = false;
        }
     }
     if(isPrime==true){
        System.out.println("n is prime number");
     }
     else{
        System.out.println("n is not prime");
     }
    }
}
}*/