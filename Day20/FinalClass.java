// if we make class final ,it stop inheritance or no one can extend it 

 final class Calc{
    public void show(){
        System.out.println("in calc show");
    }
    public void add(int a , int b){
        System.out.println(a+b);
    }
}
class AdvCalc extends Calc // error will occure
{
  
}


public class FinalClass {
    public static void main(String[] args) {
        Calc obj = new Calc();
        obj.show();
        obj.add(4,5);
    }
    
}
