public class GenericsExample {
    //Generic method: works with any type T
    public static <T> void printArray(T[] array){
        for(T item : array){
            System.out.println(item);
        }
    }

    public static void main(String[] args){
        //Array of Strings
        String[] names = {"Jenny", "Liam"};

        //Array of Integers
        Integer[] numbers = {1,2,3};

        //Call the generic method with both arrays
        printArray(names);
        printArray(numbers);
    }
 }


//class Box<T>{
//    T value; // T is a placeholder for any data type
//
//    void set(T value){
//        this.value = value;
//    }
//
//    T get(){
//        return value;
//    }
//}
//
//public class GenericsExample {
//    public static void main(String[] args){
//        //Create a Box to hold a String
//        Box<String> stringBox = new Box<>();
//        stringBox.set("Hello");
//        System.out.println("Value: " + stringBox.get());
//
//        //Create a Box to hold an Integer
//        Box<Integer> intBox = new Box<>();
//        intBox.set(50);
//        System.out.println("Value: " + intBox.get());
//    }
//
//}
