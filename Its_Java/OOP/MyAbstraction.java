package OOP;
abstract class Calculator{
public abstract void add();
}
class Math extends Calculator{
public void add(){
    System.out.println("2+2 = "+(2+2));
}
}
public class MyAbstraction {
    public static void main(String args[]){
    Calculator mc = new Math();
    mc.add();
    }
}
