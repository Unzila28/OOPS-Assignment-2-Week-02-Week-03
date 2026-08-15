public class Main {
    public static void main(String[] args) { 
        Point p1=new Point();
        Point p2=new Point(3,4);
        Point p3=new Point(p2);
        System.out.println("POINT.JAVA");
        System.out.println("Null Constructor:");
        p1.display();
        System.out.println("Parameterized Constructor:");
        p2.display();
        System.out.println("Copy Constructor:");
        p3.display();

        //triangle
        System.out.println("TRIANGLE.JAVA");
        System.out.println("null constructor");
        Point a=new Point(1,1);
        Point b=new Point(1,1);
        Point c=new Point(3,3);
        Triangle t1=new Triangle(a,b,c);
        t1.displayInfo();

        System.out.println("parameterized constructor");
        Point p4=new Point(2,4);
        Point p5=new Point(6,8);
        Point p6=new Point(10,12);
        Triangle t2=new Triangle(p4,p5,p6);
        t2.displayInfo();


        System.out.println("copy constructor");
        Triangle t3=new Triangle(p4,p5,p6);
        t3.displayInfo();

       System.out.println("LINE.JAVA"); 
       
       Line l1=new Line();
       Line l2=new Line(p1,p2);
       Line l3=new Line(l2);
       System.out.println("null constructror");
       l1.displayInfo();
       System.out.println("parameterized constructor");
       l2.displayInfo();
       System.out.println("copy constructor");
       l3.displayInfo();

    }
    
}