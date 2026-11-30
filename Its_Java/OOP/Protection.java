package OOP;
class Parent{
    protected String name = "India";

}
class westBengal extends Parent{
    public void show(){
    System.out.println("The country name of West Bengal is "+ name);
    }

}
public class Protection {

    public static void main(String[] args){
        westBengal wb = new westBengal();
        wb.show();
    }
    
}
