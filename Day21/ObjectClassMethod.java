class Laptop{
    String model;
    int price;

    public String toString(){
        return  model + " : " + price;
    }
}

public class ObjectClassMethod {
    public static void main(String[] args) {
        Laptop obj = new Laptop();
        obj.model = "Asus Vivobook";
        obj.price = 49000;

        System.out.println(obj);
        
    }
    
}
