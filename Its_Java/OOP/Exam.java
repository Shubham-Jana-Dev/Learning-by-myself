package OOP;

public class Exam {
    String blockName;
    String floor;
    int roomNumber;
    
    Exam(){
        this("B-12","II");
        System.out.println("No argument");
    }
    Exam(String blockName,String floor){
        this(blockName,floor,203);
         System.out.println("2 argument");
    }
    
    Exam(String blockName, String floor, int roomNumber){
        this.blockName = blockName;
        this.floor = floor;
        this.roomNumber = roomNumber;
        System.out.println("3 argument");

    }
    public static void main(String args[]){
        Exam OOP = new Exam();
        //Exam CD = new Exam("B-10","G");
        //Exam OS = new Exam("B-9","II",2);

    }

}
