import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


class Book3{
    Integer id;
    String title;
    String author;

    public Book3(Integer id, String title, String author){
        this.id = id;
        this.title = title;
        this .author = author;
    }

    @Override
    public String toString(){
        return "ID: " + id + " | Title: " + title + " | Author: " + author;
    }
}

class Library3 {

    List<Book3> books = new ArrayList<>();

    public void addBook(Book3 book){
        books.add(book);
    }

    public void deleteBook(Integer id){
        boolean removed = books.removeIf(book -> book.id == id);
        if(removed){
            System.out.println("Book has been deleted");
        }
        else{
            System.out.println("Book is not found");
        }
    }

    public void listBooks(){
        if(books.isEmpty()){
            System.out.println("No books in library");
        }
        else{
            System.out.println("Books in library:");
            for(Book3 book : books){
                System.out.println(book);
            }
        }
    }
}

public class MiniProjectExample2 {
    public static void main(String[] args) {
        Scanner scanner =  new Scanner(System.in);
        Library3 milletkutuphanesi = new Library3();

        while(true){
            System.out.println("\n--- Kütüphane Sistemi ---");
            System.out.println("1. Kitap Ekle");
            System.out.println("2. Kitap Sil");
            System.out.println("3. Kitapları Listele");
            System.out.println("4. Çıkış");
            System.out.print("Seçiminiz: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice){
                case 1:
                    System.out.println("Book ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();
                    System.out.println("Book header: ");
                    String title = scanner.nextLine();
                    System.out.println("Author: ");
                    String author = scanner.nextLine();
                    milletkutuphanesi.addBook(new Book3(id, title, author));
                    break;

                case 2:
                    System.out.println("Book ID which going to delete");
                    int removeId = scanner.nextInt();
                    milletkutuphanesi.deleteBook(removeId);
                    break;

                case 3:
                    milletkutuphanesi.listBooks();
                    break;

                case 4:
                    System.out.println("Program exiting");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }

    }
}
