public class Rectangle {

    private double height;
    private double width;

    private int id;

    private static int idGen = 1;

    public Rectangle() {
        this.width = 180;
        this.height = 120;

        this.id = idGen;
        idGen++;
    }
    public Rectangle(double height, double width) {

        this();

        setHeight(height);
        setWidth(width);
    }

    public void setHeight(double height) {

        if (height <= 0) {
            throw new IllegalArgumentException("Height must be > 0");
        }

        this.height = height;
    }

    public void setWidth(double width) {

        if (width <= 0) {
            throw new IllegalArgumentException("Width must be > 0");
        }

        this.width = width;
    }

    public double getHeight() {
        return height;
    }

    public double getWidth() {
        return width;
    }

    public int getId() {
        return id;
    }

    public double area() {
        return width * height;
    }

    public double perimeter() {
        return 2 * (width + height);
    }


    public String toString() {
        return "Rectangle{id=" + id +
                ", width=" + width +
                ", height=" + height + "}";
    }
}