abstract class Car{
    public abstract void Drive ();
    public void PlayMusic(){
        System.out.println("Play Music");
    }
}
class GWagon extends Car{
    public  void Drive(){
        System.out.println("Driving");
    }
}



public class AbstractKeyword {
    public static void main(String[] args) {
        Car obj = new GWagon();
        obj.Drive();
        obj.PlayMusic();
    }
    
}
