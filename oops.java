// class employee{
//     int salary;
//     String name;
//     public int getsalary(){
//         return salary;
//     }
//     public String getname(){
//      return name;
//     }
//     public void setName(String n){
//         name=n;
//     }
// }
// public class oops{
//     public static void main(String[] args){
//         employee mohit=new employee();
//         mohit.salary=400000;
//         mohit.setName(" mohit kumar ");
//         System.out.println(mohit.getname());
//          System.out.println(mohit.getsalary());
//     }
// }

// problem 1

// class cellphone{
//     public void ringing(){
//         System.out.println(" ringing");
//     }
//     public void vibrating(){
//         System.out.println("vibrating");
//     }
// }
// public class oops{
//     public static void main(String[] args){
//       cellphone mobile=new cellphone();
//         cellphone cell=new cellphone();
//         mobile.ringing();
//         cell.vibrating();
//     }
// }

// problem 2

// class square{
//     double side;
//     public double area(){
//         return side*side;
//     }
//     public double perimeter(){
//         return 4*side;
//     }



    
// public class oops{
//     public static void main(String[] args){
//         square s=new square();
//         s.side=4.82;
//     System.out.println(s.area());
//     System.out.println(s.perimeter());
//     }
// }

// problem 3
// public class oops{
//     public static void main(String[] args){
//         boolean c=true;
//         switch(c){
//             case true:
//                 System.out.println("the value is true");
//                 break;
//                 case false:
//                 System.out.println("the value is false");
//                 break;  
//         }
//     }
// }


// class student{
//     String name;
//     int roll;
//     void display(){
//         System.out.println("name:"+ name);
//         System.out.println("roll:"+ roll);
//     }
// }
//     public class oops{
//         public static void main(String[] args){
//             student s1=new student();
//             s1.name="mohit kumar";
//             s1.roll=23;
//             s1.display();
//         }
//     }

/*class car{
    String brand;
    int manufacture;
    void showdetails(){
        System.out.println("brand:"+ brand);
        System.out.println("manufacture"+ manufacture);
    }
}
public class oops{
    public static void main(String[] args){
        car c1=new car();
        c1.brand="tata";
        c1.manufacture=2020;
        c1.showdetails();
        System.out.println();
        car c2=new car();
        c2.brand="rolls royce";
        c2.manufacture=2019;
        c2.showdetails();
    }
}*/

class rectangle{
    double length;
    double breadth;
    void  rectanglearea(){
        System.out.println("area of rectangle:"+ length*breadth);
    }
}
class circle{
    double radius;
    void circlearea(){
        System.out.println("area of circle:"+3.14*radius*radius);
    }
}
class employee{
    String name;
    int salary;
    void showdetails(){
        System.out.println("name:"+ name);
        System.out.println("salary:"+ salary);
    }
}
class bankaccount{
    String name;
    int price;
    void showAccountdetails(){
        System.out.println("Holder name : "+name);
        System.out.println("Balance: "+price);
    }
}
class book{
    String autorName;
    String bookName;
    void showBookDetails(){
        System.out.println("Author Name: "+autorName);
        System.out.println("Book Name: "+bookName);
    }
}
class mobile{
    String brand;
    int price;
    void showMobileDetails(){
        System.out.println("Brand: "+brand);
        System.out.println("Price: "+price);
    }
}
class dog{
    String name;
    String breed;
    void showDogDetails(){
        System.out.println("name: "+name);
        System.out.println("breed:"+ breed);
}
}
class laptop{
    String brand;
    int price;
    void showLaptopDetails(){
        System.out.println("Brand: "+brand);
        System.out.println("Price: "+price);
    }
}
public class oops{
    public static void main(String[] args){
        rectangle r1=new rectangle();
        r1.length=50;
        r1.breadth=4;

        circle c1=new circle();
        c1.radius=7;

        employee e1=new employee();
        e1.name="mohit kumar";
        e1.salary=400000;

        bankaccount b1=new bankaccount();
        b1.name="mohit kumar";
        b1.price=500000;

        book bk1=new book();
        bk1.autorName="j.k rowling";
        bk1.bookName="harry potter";

        mobile m1=new mobile();
        m1.brand="samsung";
        m1.price=20000;
       dog d1=new dog();
       d1.name="jimmy";
       d1.breed="pocket dog";

       laptop l1=new laptop();
       l1.brand="asus";
         l1.price=50000;
         l1.showLaptopDetails();


        //  d1.showDogDetails();


        //bk1.showBookDetails();

        // System.out.println();

    //     e1.showdetails();
    //     System.out.println();

    //     c1.circlearea();
    //     System.out.println();

    //    r1.rectanglearea();
    //    System.out.println();

    //      b1.showAccountdetails();
    }
}