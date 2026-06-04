class circle{
    private int radius;
    public void setRadius(int n){
        radius=n;
    }
    public int getRadius(){
        return radius;
    }
     void  areaofcircle(){
        System.out.println("area of circle:"+3.14*radius*radius);
    }

     void perimeterofcircle(){
        System.out.println("perimeter of circle:"+2*3.14*radius);
    }
}
public class getset{
    public static void main(String[] args){
        circle c=new circle();
        c.setRadius(5);
        System.out.println(c.getRadius());
        c.areaofcircle();
        c.perimeterofcircle();
    }
}