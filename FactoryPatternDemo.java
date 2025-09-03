import src.Shape;
import src.ShapeFactory;

public class FactoryPatternDemo {
    public static void main(String[] args) {
        ShapeFactory shapeFactory = new ShapeFactory();
        Shape shape = shapeFactory.getShape("Rectangle");
        shape.draw();
        shape = shapeFactory.getShape("Circle");
        shape.draw();
        shape = shapeFactory.getShape("Square");
        shape.draw();
    }
}
