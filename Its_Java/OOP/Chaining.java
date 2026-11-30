package OOP;
class demo{
    demo(){
        this(5);
        System.out.println("This is a default constructor of demo class");
    }
    demo(int c){
        System.out.println("This is an int type constructor in the demo class.");
    }
}
public class Chaining extends demo{
    Chaining(){
        this(5);
        System.out.println("This is Default Constructor.");
    }
    Chaining(int i){
        this("Shubham");
        System.out.println("This is int type Constructor");
    }
    Chaining(String str){
        super();
        System.out.println("This is a Stirng Constructor");
    }
    public static void main(String[] args) {
          Chaining ch = new Chaining();
    }
}
 