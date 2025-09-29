public class Question45Class {
    private int xValue;
    private int yValue;

    public Question45Class(int xValue, int yValue) {
        this.xValue = xValue;
        this.yValue = yValue;
    }

    //A method that returns the distance between two points.
    // If pointObject1 and pointObject2 are Question45Class objects,
    // then pointObject1.getDistance(pointObject2) returns the distance
    // between pointObject1 and pointObject2.
    public double getDistance(Question45Class otherPoint) {
        double xDifSquare =Math.pow((otherPoint.getXValue() - xValue), 2);
        double yDifSquare =Math.pow((otherPoint.getYValue() - yValue), 2);
        return Math.sqrt(xDifSquare+yDifSquare);
    }

    //A method that returns one property of the line containing the two points.
    // Two points on a line can be used to describe various properties of the line,
    // such as the line is vertical, horizontal, or slanted.
    // If pointObject1 and pointObject2 are Question45Class objects,
    // then pointObject1.lineProperties(pointObject2) returns “Vertical”,
    // “Horizontal”, or “Slanted”.
    public String lineProperties(Question45Class otherPoint) {
        String property = "";
        if (xValue - otherPoint.xValue == 0 ){
            property = "Vertical.";
        } else if (yValue - otherPoint.yValue == 0){
            property = "Horizontal.";
        } else {
            property = "Slanted.";
        }
        return  property;
    }

    //A method that returns the slope of the line containing
    // the two points as “undefined”, 0.0 or a real number.
    public String lineSlope(Question45Class otherPoint) {
        double slope;
        String message = "";
        if (xValue - otherPoint.xValue == 0 ){
            message = "undefined";
            slope = -0.123;
        } else if (yValue - otherPoint.yValue == 0) {
            slope = 0.0;
        }
        else {
            if (xValue - otherPoint.getXValue() > 0) {
                slope = ((yValue - otherPoint.getYValue()) *1.0) / (xValue - otherPoint.getXValue());
            } else {
                slope = ((otherPoint.getYValue() - yValue)*1.0) / (otherPoint.getXValue() - xValue);
            }
        }
        if (message.equals("")){
            message+= "" + slope;
        }
            return message;

    }

    @Override
    public String toString() {
        return "(" + xValue +"," + yValue +")";
    }

    public int getXValue() {
        return xValue;
    }

    public void setXValue(int xValue) {
        this.xValue = xValue;
    }

    public int getYValue() {
        return yValue;
    }

    public void setYValue(int yValue) {
        this.yValue = yValue;
    }
}
