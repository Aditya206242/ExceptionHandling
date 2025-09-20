package WithExceptionHandling;

public class MultipleCatchExample {


    public static void main(String[] args) {

        try{
            int a= 5;
            int b = 1;
            int res = a/b;

            String msg1 = "hello Aditya";
            String msg2 = null;
            System.out.println("length of msg1: "+msg1.length());
            System.out.println("length of msg2: "+msg2.length());

            // ⚡ NOTE 1:
            // Exception jis line par occur hoti hai (yaha "msg2.length()"),
            // uske baad ka code try block me execute nahi hota,
            // aur turant control catch block me chala jata hai.

            // ⚡ NOTE 2:
            // Multiple catch vs Single catch:
            // 👉 Agar 2-3 alag exceptions aa sakti hain → multiple catch block likhna better hai.
            // 👉 Agar bahut saari exceptions aa sakti hain → har ek ke liye catch block likhna time waste hoga,
            //    is case me ek hi generic catch(Exception e) block likhna better hai.
            // ✔️ Remember: Sabse pehle wahi catch execute hoga jiska exception pehle occur karega.

        } catch (ArithmeticException e) {
            System.out.println("Excepion occured: "+e.getMessage()+"----"+e.getClass());

        }catch(NullPointerException e){
            System.out.println("Excepion occured: "+e.getMessage()+"----"+e.getClass());

        }

    }
}
