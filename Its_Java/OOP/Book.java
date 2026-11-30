package OOP;

public class Book {
    String name;
    int page;
    Book(){
        name = "Java Book";
        page = 500;
    }
    Book(String name, int page){
        this.name = name;
        this.page = page;
    }
    void dispaly(){
        System.out.println("Book name: "+this.name+" ("+this.page+")");
    }
    public static void main(String[] args){
        Book dc = new Book();
        dc.dispaly();
        Book pc = new Book("Python Book",340);
        pc.dispaly();
    }
}
