class Shape2{
    public void draw(){
        System.out.println("draw something");
    }
}

class Circle extends Shape2{
    @Override
    public void draw(){
        System.out.println("draw circle");
    }
}

class Square extends Shape2{
    @Override
    public void draw(){
        System.out.println("draw square");
    }
}

class Triangle extends Shape2{
    @Override
    public void draw(){
        System.out.println("draw triangle");
    }
}

public class MethodOverriding2 {
    public static void main(String[] args){
        Circle circle = new Circle();
        Square square = new Square();
        Triangle triangle = new Triangle();
        circle.draw();
        square.draw();
        triangle.draw();
    }
}
