// NESTED LOOP ///
/*public class pattern1{
    public static void main(String args[]){
        for(int line = 1; line<=5; line++){
            for(int star =1; star<=line ; star ++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

// inverted pattern //

/*public class pattern1{
    public static void main(String args[]){
        int n =4;
        for(int line = 1; line<=n; line++){
            for(int star =1; star<=n-line+1 ; star ++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}*/

//// PRINT HALF PYRAMID PATTERN ////
/*public class pattern1{
    public static void main(String args[]){
        int n = 4;
        for(int line = 1; line<=n; line++){
            for(int number =1; number<=line ; number ++){
                System.out.print(number);
            }
            System.out.println();
        }
    }
} */

///PRINT CHARACTER PATTERN ///
/*public class pattern1{
    public static void main(String args[]){
        int n = 4;
        char ch = 'A';
        //OUTER LOOP //
        for(int line =1 ; line<=n; line++){
            /// inner loop 
            for(int chr =1;chr<=line;chr++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
} */ 



