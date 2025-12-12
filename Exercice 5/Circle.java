class Circle extends Shape {
    final static double PI = 3.141592564;
    private double radius;
    private double surface;
    
    public Circle() {
        radius = 0;
        surface = 0;
    }
    
    public Circle(double x, double y, double r) {
        super(x, y);
        radius = r;
        surface = PI * radius * radius;
    }
    
    public void setRadius(double r) {
        radius = r;
        surface = PI * radius * radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public double getSurface() {
        return surface;
    }
    
    public void setSurface(double s) {
        surface = s;
    }
    
    public String toString() {
        return super.toString() + " Rayon : " + radius + " Surface : " + surface;
    }
}

