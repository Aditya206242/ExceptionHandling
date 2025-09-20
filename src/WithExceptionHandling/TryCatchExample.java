package WithExceptionHandling;

public class TryCatchExample {
    public static void main(String[] args) {

        int a= 5;
        int b =0;
        int res = 0;

        try{

            // ⚡ NOTE:
            // Try block me jaise hi exception occur hota hai,
            // control turant catch block me chala jata hai.
            // Exception ke baad ka koi bhi code try block me execute nahi hota.

            System.out.println("before exception occur in Try block");
            // 👉 Ye line print hogi

            res= a/b;
            // ❌ Yaha ArithmeticException aayega (divide by zero)

            System.out.println("after exception occur in Try block");
            // ❌ Ye line print nahi hogi, kyunki exception ke baad direct catch block execute hoga.

        } catch (Exception e) {
            // ⚡ Catch block me hum exception ko handle kar rahe hain
            System.out.println(e.getMessage()+"-----"+e.getClass());
            // 👉 Ye line print hogi: " / by zero ---- class java.lang.ArithmeticException "
        }

        // 👍 Exception handle hone ke baad program continue karega
        System.out.println("a is : "+a);
        System.out.println("b is : "+b);
        System.out.println("res is : "+res);

    }
}
