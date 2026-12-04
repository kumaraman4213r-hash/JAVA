class A{
    public void show1(){
        System.out.println("in a show1");
    }

}
class  B extends A{
    public void show2(){
        System.out.println("in a show2");
    }

}
public class UpDownCasting {
    public static void main(String[] args) {
        A obj  = new B(); //upcasting
        obj.show1();

        B obj1 = (B) obj;  //DownCasing
        obj1.show2();
    }
    
}
