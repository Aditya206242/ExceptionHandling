package WithExceptionHandling;

/*
 ✍️ Interview Question:
 👉 Can you write a try block without a catch block in Java?

 ✅ Answer: Yes, you can.
    A try block can exist without a catch block **if it is followed by a finally block**.
    This ensures that important cleanup code (like closing connections, files, etc.)
    will always execute, even if an exception occurs.
*/

public class FinallyExample {

    public static void main(String[] args) {

        int a = 10;
        int b = 0;
        int res = 0;

        try {
            // ⚡ Risky Code: Division by zero may cause exception
            res = a / b;

        } catch (Exception e) {
            // 👉 Catch block handles the exception
            System.out.println("msg: " + e.getMessage());

        } finally {
            // 👍 Finally block always executes (whether exception occurs or not)
            System.out.println("a is :" + a);
            System.out.println("b is: " + b);
            System.out.println("res is: " + res);
        }
    }
}
