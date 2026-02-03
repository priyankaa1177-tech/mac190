package hw5;

public class Pyramid  extends  Triangle{

    private double pyramidHeight ;

    public Pyramid(){
        super();
        pyramidHeight=0;
    }

    public Pyramid(double l){
        super(l);
        pyramidHeight = Math.abs(l) ;
    }

    public Pyramid(double a,double b,double c){
        super(a , b);
        pyramidHeight=Math.abs(c);
    }

    public Pyramid(Triangle t , double h){
        super(t);
        pyramidHeight = Math.abs(h);
    }

    public Pyramid(Pyramid p){
        super(p);
        pyramidHeight = p.pyramidHeight;
    }

    public Triangle getBaseTriangle(){
        return new Triangle(this);
    }

    public double getPyramidHeight(){
        return pyramidHeight ;
    }

    public void setPyramidHeight(double h){
        pyramidHeight=Math.abs(h);
    }

    public double volume( ){
        return (1.0/3.0)* area() * pyramidHeight ;
    }

    public String toString(){
        return "Pyramid{ baseTriangle=" + getBaseTriangle() +
                " , pyramidHeight=" + pyramidHeight + "}";
    }

    public boolean equals(Pyramid o){
        if(o==null) return false;
        if(this==o) return true;

        return pyramidHeight==o.pyramidHeight && super.equals(o);
    }

    public Pyramid add(Pyramid p){
        Triangle t = super.add(p);
        double h = (pyramidHeight + p.pyramidHeight)/2;
        return new Pyramid(t , h);
    }

    public static Pyramid add(Pyramid s , Pyramid p){
        Triangle t = Triangle.add(s , p);
        double h = (s.pyramidHeight+p.pyramidHeight)/2;
        return new Pyramid(t,h);
    }

}
