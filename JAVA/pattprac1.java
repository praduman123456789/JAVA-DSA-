//// PATTERN PRACTICE QUESTION ///
/// 1. inverted half pyramid 
/*public class pattprac1{
    public static void main(String arg[]){
        int n = 5;
        for(int line=1;line<=5;line++){
            for(int number=1; number<=n-line+1; number++){
                System.out.print(number);
            }
            System.out.println();
        }
    }
}*/

/// 2. Floyd's Triangle pattern:
public class pattprac1{
    public static void main(String arg[]){
        int num = 1; 
        for(int line = 1; line<=5; line ++){
            for(int number = 1;number<=line;number++){
            System.out.print(num);
            num++;
            }
            System.out.println();
    }
        }
        
    }

