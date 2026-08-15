
public class Line {
    private Point start;    
    private Point end;

    // Default constructor
    public Line() {
        this.start = new Point(0, 8);
        this.end = new Point(0, 8);
    }

    // Parameterized constructor
    public Line(Point p1, Point p2) {
        this.start = new Point(p1);
        this.end = new Point(p2);
    }

    // Copy constructor
    public Line(Line other) {
        this.start = new Point(other.start);
        this.end = new Point(other.end);
    }

    //scanner class
   // public void inputLine(){
     //   Scanner sc=new Scanner(System.in);
 // System.out.println("ENTER START POINT");
 //this.start=sc.nextPoint;
//    }

    //toString
    public String toString(){
        return "  ";
    }

    //display
    public void displayInfo(){
        System.out.println("Line Points:  "+start+"  "+end);
    }
}
