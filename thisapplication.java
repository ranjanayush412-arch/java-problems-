//APPLICATTION OF THIS KEYWORD (6)......

//1.....
// this used to refer current class instance variable ......

// class student{
//     String name;
//     int roll;
//     student(String name, int roll){
//         this.name=name;
//         this.roll=roll;
//     }
//     void display(){
//         System.out.println("name: "+name);
//         System.out.println("roll: "+roll);
//     }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student("Ayush", 21);
//         s1.display();
//     }
// }

//2.....
// this used to call current class method......


// class student{
//     void display(){
//         System.out.println("inside display method");
//     }
//     void show(){
//         this.display();
//         System.out.println("inside show method");
//     }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student();
//         s1.show();
//     }
// }

//3.....
// this used to call current class constructor.......
//paramterized constructor calling non parameterized constructor using this() keyword.......


// class student{
//     String name;
//     int roll;
//     student(){
//         System.out.println("non parameterized constructor");
//     }
//     student(String name, int roll){
//         this();
//         System.out.println("parameterized constructor");
//     }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student("Ayush", 21);
//     }
// }

//non parameterized constructor calling parameterized constructor using this() keyword.......


// class student{
//     String name;
//     int roll;
//     student(){
//         this("Ayush", 21);
//         System.out.println("non parameterized constructor");
//     }
//     student(String name, int roll){
//         System.out.println("parameterized constructor");
//     }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student();
//     }
// }

//4....
// this used to pass current class object as a parameter to another method .......


// class student{
//     void display(){
//         System.out.println("display method unnder student class");
// }
// void sendObject(){
//     helper.show(this);// this-> s1
// }
// class helper{
//     static void show(student s1){ // calling student class 
//         System.out.println("show method under helper class");
//         s1.display();
//     }
// }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student();
//         s1.sendObject();
//     }
// }


//5...
// this is used to pass current class object as a parameter to a constructor...

// class student{
//     void display(){
//         System.out.println("display method under student class");
//     }
//     void sendObject(){
//         helper h1=new helper(this);
//     }
//     class helper{
//         helper(student s1){ // constructor ...
//             System.out.println("helper class constructor");
//             s1.display();
//         }
//     }
// }
// public class thisapplication{
//     public static void main(String[] args){
//         student s1=new student();
//         s1.sendObject();
//     }
// }


//6
// this is used to return current class object from a method.......
 
class student{
    String name;
    int roll;
    void display(){
        System.out.println("name: "+name);
        System.out.println("roll: "+roll);
    }
    student setName(String name){
        this.name=name;
        return this; // this->s1..
    }
    student setroll(int roll){
        this.roll=roll;
        return this;
    }
}
public class thisapplication{
    public static void main(String[] args){
        student s1=new student();
        s1.setName("Ayush").setroll(21).display();
      
    
    }
}