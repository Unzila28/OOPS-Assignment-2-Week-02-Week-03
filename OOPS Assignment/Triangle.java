public class Triangle {
    private Point p1;
    private Point p2;
    private Point p3;

    //null constructor
    public Triangle() {
        this.p1 = new Point(1, 1);
        this.p2 = new Point(1, 1);
        this.p3 = new Point(3, 3);
    }
    //parameterized constructor
    public Triangle(Point p1, Point p2, Point p3) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
    }
    //copy constructor
    public Triangle(Triangle existingobj) {
        this.p1 = existingobj.p1;
        this.p2 = existingobj.p2;
        this.p3 = existingobj.p3;
    }

    //distanceTo method to calculate distance between two points
    public double distanceTo(Point p1, Point p2) {
        double x1 = this.p1.getx();
        double y1 = this.p1.gety();
        double x2 = this.p2.getx();
        double y2 = this.p2.gety();
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }
    //calculate side lengths
    public double getSideA(){
    return distanceTo(p2, p3); 
    }
    public double getSideB(){
    return distanceTo(p1, p3);
    }
    public double getSideC(){
    return distanceTo(p1, p2);
    }

    //display function
    public void displayInfo(){
        System.out.println("triangle points:  "+p1+" , "+p2+" , "+p3);
    }
    }

