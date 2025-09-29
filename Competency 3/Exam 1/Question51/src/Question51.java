public class Question51 {
    private double length;
    private double width;

    public Question51() {
        this(1.0,1.0);
    }

    public Question51(double length, double width) throws IllegalArgumentException {
        if(length > 0.0 && length < 25.0){
        this.length = length;}
        else{
            throw new IllegalArgumentException("Value out of Range");
        }
        if(width > 0.0 && width < 25.0 ){
            this.width = width;}
        else{
            throw new IllegalArgumentException("Width Value out of Range");
        }
    }


    public double getLength() {
        return length;
    }

    public void setLength(double length) throws  IllegalArgumentException {
        if(length > 0.0 && length < 25.0){
            this.length = length;}
        else{
            throw new IllegalArgumentException("Value out of Range");
        }

    }

    public double getWidth() {
        return width;
    }

    public void setWidth(double width) throws IllegalArgumentException {
        if(width > 0.0 && width < 25.0 ){
            this.width = width;}
        else{
            throw new IllegalArgumentException("Width Value out of Range");
        }
    }

    public double getPerimeter() {
        return (2 * width + 2 * length);
    }

    public double getArea() {
        return (width * length);
    }

    @Override
    public String toString() {
        return "Question51 Rectangle{" +
                "length=" + length +
                ", width=" + width +
                ", perimeter=" + getPerimeter() +
                ", area=" + getArea() +
                '}';
    }
}
