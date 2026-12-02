// when we make mathod final  no one can override

  class Calc{
    public  final void show(){ // final method
        System.out.println("By Ujjawal");
    }
    public void add(int a , int b){
        System.out.println(a+b);
    }
}
class AdvCalc extends Calc 
{
  public void show(){
    System.out.println("By Aman");
  }
}


public class FinalMetodh {
    public static void main(String[] args) {
        AdvCalc obj = new AdvCalc();
        obj.show();
        obj.add(4,5);
    }
    
}
