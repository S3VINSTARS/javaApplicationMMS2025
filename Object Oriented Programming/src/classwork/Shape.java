
package classwork;

public class Shape {
    void draw() {
        System.out.println("Draw a Shape");
    }
}
 

class Circle extends Shape {
    void draw() {
        System.out.println("Draw a Circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Draw a Rectangle");
    }
}

class Triangle extends Shape {
    void draw() {
        System.out.println("Draw a Triangle");
    }
}

public class ShapeDemo {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.draw();

        s = new Rectangle();
        s.draw();

        s = new Triangle();
        s.draw();
    }
}