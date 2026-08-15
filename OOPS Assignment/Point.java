public class Point {
    private double x;
    private double y;
    private Point p1;
    private Point p2;

    //null constructor
    Point(){
        this.x=0;
        this.y=0;
    }

    //parameterized constructor
    Point(double x,double y){
        this.x=x;
        this.y=y;
    }

    //copy constructor
    Point(Point existingobj){
        this.x=existingobj.x;
        this.y=existingobj.y;
    }

    //display function
    public void display(){
        System.out.println(this.x);
        System.out.println(this.y);
    }

    //setters
    public void set(double x,double y){
        this.x=x;
        this.y=y;
    }

    //getters
    public double getx(){
        return this.x;
    }

    public double gety(){
        return this.y;
    }

    //toString method
    public String toString(){
        return " "+this.x+","+this.y+" ";
    }

    //distanceTo method to calculate distance between two points
    public double distanceTo(Point p1, Point p2) {
        double x1 = this.p1.getx();
        double y1 = this.p1.gety();
        double x2 = this.p2.getx();
        double y2 = this.p2.gety();
        return Math.sqrt(Math.pow((x2 - x1), 2) + Math.pow((y2 - y1), 2));
    }
}
