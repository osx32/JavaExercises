import java.lang.String;

class Book2{
    public String title;
    public String author;
    public Integer price;

    public Book2(String title, String author, Integer price){
        this.title = title;
        this.author = author;
        this.price = price;
    }

    @Override
    public String toString(){
        System.out.println("Title: " + title + " Author: " + author + " Price: " + price);
        return null;
    }
}


public class ToStringMethodOverrideExample2 {
    public static void main(String[] args) {
        Book2 book2 = new Book2("Ready Player One,", "Ernest Cline,", 110);
        book2.toString();
    }
}
