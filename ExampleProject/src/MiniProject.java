import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

interface Book{
    public String title = "";
    public String author = "";

    void addBook(String title, String author);
    void listBook();

}

class Member{
    public String name="";
    public Integer id=0;

    HashMap<String, Integer> personList = new HashMap<>();
    public void makeAccount(String name,Integer id){
        personList.put(name,id);
    }

    public void listAccount(){
        for(String i: personList.keySet()){
            System.out.println("Person name: " + i + " Person id: " + personList.get(i));
        }
    }


}

class Library1 extends Member implements Book{
    HashMap<String, String> bookInventory = new HashMap();
    @Override
    public void addBook(String name,String author){
        bookInventory.put(name,author);
    }

    @Override
    public void listBook(){
        for(String i: bookInventory.keySet()){
            System.out.println("Book name: " + i + " Author name: " + bookInventory.get(i));
        }
    }
}


public class MiniProject {
    public static void main(String[] args) {
        Library1 lib1 = new Library1();
        lib1.addBook("Ready Player One","Ernest Cline");
        lib1.listBook();

        lib1.makeAccount("Kaan", 32);
        lib1.listAccount();
    }


}
