package WithExceptionHandling;

public class ThrowExample {

    public static void main(String[] args) {

        int a= 20;
        try{
            if(a==10){
                System.out.println("a is:  "+a);
            }
            if(a==20){
                throw new RuntimeException("a is 20 so Thorowing exception");
            }
        }catch (Exception e){
            System.out.println("exception occured: "+e.getMessage()+"---"+e.getClass());

        }

        // ⚡ NOTE 1:
        // "throw" keyword ke through hum explicitly exception throw kar sakte hain.
        // 👉 Matlab humein zaroori nahi ki real error aaye,
        //    hum apni condition ke basis par exception throw kar sakte hain (jaise a==20 case).

        // ⚡ NOTE 2:
        // Jab bhi "throw" use karte hain, tab bhi humein try-catch block ki zarurat hoti hai
        // taki exception ko handle kiya ja sake aur program crash na ho.

    }
}
