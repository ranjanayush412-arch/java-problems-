public class abstaction
{
	public static void main(String[] args) {
		//vehicle v=new car();//upcasting....
		//v.start();//dyanmic method dispatch.....
        // animal a=new dog();
        // a.sound();
        // A a=new C();
        // a.sound();
     vehicle.honking();
     vehicle v=new car();
     v.sound();
	}
}
// abstract class vehicle{
//     abstract void start();// abstract method  
//     void honk(){ // concrete class 
//         System.out.println("Honking.....");
//     }
// }
// class car extends vehicle{
//     void start(){
//         System.out.println("car start with key!!");
//     }
// }
// class scooter extends vehicle{
//     void start(){
//         System.out.println("Scooter start with kick");
//     }
// }
//1. method abstrac bna rhe to class ko vi absstarct banana pdega ..
//2.ek abstarct class ke andar abstract method v reh skta ha aur concrete method v reh skta ha ...
//3.child class ke andar abstrct method ka use krna he pdega ..
//4. abstarct class ka object nhi ban skta ...
//5.(0-100%)-> also known as ....


// interface animal{ // it is the blueprint of the class...  
//     void sound(); // by deafult public and abstarct method hota ha interface ke andar...
//     int a=10; // by default public static final variable hota ha interface ke andar...
// }
// class dog implements animal{
//     public void sound(){
//         System.out.println("Dog barks...");
//     }
// }

// interface A{

//     void sound();
// }
// interface B{
//     void walk();
// }
// class C implements A,B{
//   public   void sound(){
//         System.out.println("Sound of C");
//     }
//     public void walk(){
//         System.out.println("C is walking");
//     }
// }

interface vehicle{
    void sound();
    static void honking(){
        System.out.println("Honking.....");
    }
}
class car implements vehicle{
    public void sound(){
        System.out.println("car sound with key!!");
    }
}