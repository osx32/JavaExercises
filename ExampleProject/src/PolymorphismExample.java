class Shape{
    void draw(){
        System.out.println("draw something");
    }
}

class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("draw circle");
    }
}

class Square extends Shape{
    @Override
    void draw(){
        System.out.println("draw square");
    }
}

class Triangle extends Shape{
    @Override
    void draw(){
        System.out.println("draw triangle");
    }
}

public class PolymorphismExample {
    public static void main(String[] args) {
        Circle circle = new Circle();
        Square square = new Square();
        Triangle triangle = new Triangle();

        Shape[] shapes = new Shape[3];
        shapes[0] = new Circle();
        shapes[1] = new Square();
        shapes[2] = new Triangle();
        for(Shape s : shapes){
            s.draw();
        }

    }
}

