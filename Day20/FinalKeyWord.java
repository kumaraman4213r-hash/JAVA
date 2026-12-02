// when applied to a variable, final turns it into a constant. Once you assign a value to it, Java locks it so it cannot be changed later.
 public class FinalKeyWord {
    public static void main(String[] args) {
        final int num = 8;
       // num = 9;
        System.out.println(num);
    }
    
}
