package WithExceptionHandling;



// 👉 throws is a keyword in Java used in a method declaration to specify the checked exceptions that the method might throw.

// ✍️ Note 1:
// 👉 When you write a Checked Exception in any method,
//    you MUST add it in the 'throws' keyword in the method signature,
//    otherwise it will give a compile-time error ⚠️
//
// 👉 When you write an Unchecked Exception in any method,
//    there is NO need to add it in the method signature with 'throws' ✅
//
// 🔽 Example is shown in the below code...



public class ThrowsException {
    public  static  void demo() throws IllegalAccessException, InterruptedException {
        int a= 5;

        if(a==5){

            throw new RuntimeException("a is 5 so throwing  runtime exception ");
            // ✅ Unchecked → कोई throws की ज़रूरत नहीं
        } // there is no error because runtimeExpception is Unchecked exception

        if(a==20){
            throw new IllegalAccessException(" a is 20 so throwing IllegalAccessException ");
            // it will thorw error because its checked exception so we have to add in method signature
            // with in throws keyword when method is creating

            // ❌ Checked → method signature में throws लिखना ज़रूरी
        }

        if(a==30){
            throw new InterruptedException(" a is 30 so throwing Interrupted Exception ");
            // it will throw error because its checked exception so we have to add in method signature
            // with throws keyword when method is creating
            // ❌ Checked → method signature में throws लिखना ज़रूरी
        }

        if(a==40){
            throw new ArrayIndexOutOfBoundsException(("a is 40 so throwing ArrayIndexOutOFBoundsExpection "));
            // no give any  error and no neend to add this excetion in method signature
            // because its uncheckException

            // ✅ Unchecked → कोई throws की ज़रूरत नहीं
        }
    }


    public static void main(String[] args) {

        try{
            ThrowsException.demo();
        }catch (Exception e ){
            System.out.println("msg occured: "+ e.getMessage()+"---"+e.getClass());
        }

    }
}
