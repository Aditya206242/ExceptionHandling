package BeforeExceptionHandling;

import java.util.Scanner;

public class Demo {
    public static  void main(String [] args){
        int a = 5;
        int b= 0;
        int res = a/b;  // exception occur here so after this code will not proceed


        // ye bale bhi a and b bhi print nhi hoge
        System.out.println("a is: "+a);
        System.out.println("b is: "+b);


        System.out.println(res);
    }

    // notes at what line of exception after that code will not run

}
