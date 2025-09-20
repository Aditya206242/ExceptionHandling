package UserDefinedCustomExceptions;

public  class SampleClass extends Exception {

    public static void main(String[] args) {
        try{
            String user = null;
            if(user==null){
                throw new UserNotFoundException("USER NOT FOUND");
            }

        }catch (Exception e) {
            System.out.println("Msg: "+e.getMessage()+"----"+e.getClass());


        }

    }



}



