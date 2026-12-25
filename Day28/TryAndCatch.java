public class TryAndCatch {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;

        try{
            j = 18/i;
        }
        catch(ArithmeticException e){
            System.out.println("Something went Wrong..");
        }
        System.out.println(j);
        System.out.println("Bye");
    }
    
}
