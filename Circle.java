class Circle implements Shape{
    double r;
    Circle(double r){
        r = r;
    }
    public void area(){
        System.out.println(2*3.14*r);
    }
    public void perimeter(){
        System.out.println(3.14*r*r);
    }
}