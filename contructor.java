// public class constructor
// { 
//     String name;
//     int roll;
//     constructor(){
//         name="unknown";
//     }
//    constructor(String s){
//        name=s;
//    }
//    constructor(String s, int m){
//      name=s;
//      roll=m;
//    }
//    void display(){
//       System.out.println("name:" +name);
//       System.out.println("roll:"+roll);
//    }
// 	public static void main(String[] args) { 
// 	    constructor m1=new constructor();
// 	    constructor m2=new constructor("mohit");
// 	    constructor m3=new constructor("mohit", 21);
// 	    m1.display();
// 	    m2.display();
// 	    m3.display();
// 	}
// }




//  class Student{
//     String name; // indstance variable
//     int age;
//     String city;
//     void display(){ // instance method
//         System.out.println(name);
//          System.out.println(age);
//         System.out.println(city);
//     }
//     Student(){
//         name="Unknown";
//         age= 0;
//         city="Unknown";

//     }
//     Student(Student s){
//     name=s.name;
//     age=s.age;
//     city=s.city;
//     }
//     // Student(String s, int a){
//     //     name=s;
//     //     age=a;
//     //     city="Unknown";
//     // }
//     // Student(String s,int a,String c){
//     //     name=s;
//     //     age=a;
//     //     city=c;
//     // }
// }
// public class contructor{
//     public static void main(String[] args){
//         Student s1=new Student();
//         Student s2= new Student(s1);
//         //Student s3=new Student("Ayush",21);
//         //Student s4=new Student("Ayush",21,"Delhi");
//         s1.display();
//         s2.display();
//         // s3.display();
//         // s4.display();
//     }
// }

// class student{
//     String name;// instance variable
//     int age;
//     student(String s, int a){// parameterized constructor
//         name=s;
//         age=a;
//     }
//     student(student s){ // copy constructor
//         name=s.name;
//         age=s.age;
//     }
//     void display(){// instance method
//         System.out.println("name:"+name);
//         System.out.println("age:"+age);
//     }

// }
// public class contructor{
//     public static void main(String[] args){
//         student s1=new student("Ayush ", 21);// parameterized constructor
//         student  s2=new student(s1);// copy constructor
//          s1.display();
//          s2.display();
//     }
// }

class car{
    String brand;
    int price;
    car(String brand,int price){
        this.brand=brand;
        this.price=price;
    }
    car(car c){
        this.brand=c.brand;
        this.price=c.price;
    }
    void display(){
        System.out.println("brand: "+brand);
        System.out.println("price: "+ price);
    }
}
public class contructor{
    public static void main(String[] args){
        car c1=new car("BMW", 5000000);
        car c2=new car(c1);
        c2.display();
    }
}

