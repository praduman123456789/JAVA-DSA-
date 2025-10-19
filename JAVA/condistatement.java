////////// IF ELSE STATEMENT//////

/*import java.util.*;
public class condistatement {
    public static void main(String args[]){
        //int age = 22 ;
        Scanner sc = new Scanner(System.in);
        int age = sc.nextInt();
        if(age>=18){
            System.out.println("you can vote"); 
        }
        else{
            System.out.println("you can not vote");
        }

    }
    
}*/

/*Print largest of 2 :

import java.util.*;
public class condistatement{
    public static void main(String args[]){
        int A =1;
        int B = 3;
        if(A>B){
            System.out.println("A is larger than B");
        }
        else{
            System.out.println("B is larger than A");
        }
    }
}*/
  

//Print if a number is even or odd: 

/* import java.util.*;
 public class condistatement{
public static void main(String args[]){
    Scanner sc = new Scanner(System.in);
    int number = sc.nextInt();
    if(number % 2 == 0) {
        System.out.println("given number is even ");
    }
    else{
        System.out.println("given number is odd") ;
    }
 }
}*/


////// ELSE IF STATEMENT  : ///// 
/*import java.util.*;
 public class condistatement{
public static void main(String args[]){
    int age = 22;
    if(age>18) {
        System.out.println("adult");
    }
    else if(age>13 && age<18){
        System.out.println("teenager");
    }
    else{
        System.out.println("child") ;
    }
 }
}*/


/// INCOME TAX CALCULATOR /// 
/*import java.util.*;
public class condistatement{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();
        int tax;
        if(income<500000){
            tax = 0;
        }
        else if(income>500000 && income<100000){
            tax= (int) (income*0.2);
        }
        else{
            tax = (int) (income *0.3);
        }
        System.out.println("your tax is :" + tax);
    }
}*/


//// LARGEST OF 3 :////
/*import java.util.*;
public class condistatement{
    public static void main(String args[]){
        int A =1;
        int B = 3;
        int C = 6;
        if(A >= B && A >= C){
            System.out.println("A is largest ");
        }
        else if(B >= C){
            System.out.println("B is largest "); 
        }

        else{
            System.out.println("C is largest");
        }
    }
}*/

/////////// TERNARY OPERATOR ///////// 
/*import java.util.*;
public class condistatement{
    public static void main(String args[]){
        /*int number = 4 ;
        String type = ((number % 2 ==0))?"even":"odd";
        System.out.println(type);
    Scanner sc = new Scanner(System.in);
       int marks = sc.nextInt();
    String report  = marks>=33? "Pass" : "Fail" ;
     System.out.println(report);
    }
}  */  

////////// SWITCH STATEMENT ///////
 /* 
import java.util.*;
public class condistatement{
    public static void main(String args[]){
        int number = 4; 
        switch(number) {
            case 1 : System.out.println("ajmer");
                     break;
            case 2 : System.out.println("jaipur");
                     break;
            case 3 : System.out.println("udaipur");
                     break;
            default : System.out.println("india");;
        }
    }
} */

//// CALCULATOR////
/*import java.util.*;
public class condistatement{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter a : ");
        int a = sc.nextInt() ;
        System.out.println("enter b : ");
        int b = sc.nextInt() ;
        System.out.println("entere operator : ");
        char operator = sc.next().charAt(0) ;
        switch(operator){
            case '+': System.out.println(a+b);
                      break ;
            case '-': System.out.println(a-b);
                      break;
            case '*': System.out.println(a*b);
                      break;
            case '/': System.out.println(a/b);
                      break;
            case'%' : System.out.println(a%b);
                      break ;
            
            default : System.out.println("wrong operator");
        
        }
        
    }
}*/






