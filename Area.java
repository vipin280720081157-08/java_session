class Area {

    void calculate(double r) {
        System.out.println("Area of Circle: " + (3.14 * r * r));
    }

    void calculate(int l, int b) {
        System.out.println("Area of Rectangle: " + (l * b));
    }

    void calculate(float b, float h) {
        System.out.println("Area of Triangle: " + (0.5 * b * h));
    }

    public static void main(String[] args) {

        Area a = new Area();

        a.calculate(5.0);      
        a.calculate(10, 5);     
        a.calculate(4.0f, 6.0f); 
    }
}