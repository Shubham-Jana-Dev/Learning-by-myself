package OOP;

public class Exceptions {
    public static void main(String args[]){
    int b = 0;
    int c = 34;
    double a = 0.0;
    try{
        a = c/b;
    }
    catch(Exception e){
        System.out.println("Sorry there is a problem :(");
    }
    System.out.println(a);

    }
}
