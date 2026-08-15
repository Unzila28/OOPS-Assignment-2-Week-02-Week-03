class ComplexNumber{
    //attributes
    private double real;
    private double imaginary;

    //null constructor
    ComplexNumber(){
        this.real=0;
        this.imaginary=0;
    }

    //parameterized constructor
    ComplexNumber(double real,double imaginary){
    this.real=real;
    this.imaginary=imaginary;
    }

    //setters
    public void set(double real,double imaginary){
    this.real=real;
    this.imaginary=imaginary;
    }

    //getters
    public double getreal(){
        return this.real;
    }
    public double getimaginary(){
        return this.imaginary;
    }

    //addition of complex numbers
    public ComplexNumber add(double real,double imaginary){
        return new ComplexNumber(this.real + real, this.imaginary + imaginary);
        //ComplexNumber c=new ComplexNumber();
        //c.real=this.real+real;
        //c.imaginary=this.imaginary+imaginary;
        //return c;
    }

    //subtraction of complex numbers
    public ComplexNumber subtract(double real,double imaginary){
        return new ComplexNumber(this.real - real, this.imaginary - imaginary);
        //ComplexNumber c=new ComplexNumber();
        //c.real=this.real-real;
        //c.imaginary=this.imaginary-imaginary;
        //return c;
    }

    public void displayInfo() {
        System.out.println("Real Part: " + real);
        System.out.println("Imaginary Part: " + imaginary);
        System.out.println("addition of complex numbers: "+add(real,imaginary));
        System.out.println("subtraction of complex numbers: "+subtract(real,imaginary));
    }

    public static void main(String[] args) {
        ComplexNumber c1 = new ComplexNumber(3, 4);
        ComplexNumber c2 = new ComplexNumber(1, 2);

        c1.displayInfo();
        c2.displayInfo();
    }
}