@FunctionalInterface
interface A
{
    void show();
    
}
// class B implements A
// {
//     public void show()
//     {
//         System.out.println("In Show");
//     }
// }

public class Functionallnterface 
{
    public static void main(String[] args)
    {
        A obj = new A()
        {
            public void show()
            {
                System.out.println("in show");
            }
        };
        obj.show();
    }
}
