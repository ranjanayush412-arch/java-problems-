class Animal{
    void sound(){
        System.out.println("animal makes sound");
    }
}
class dog extends Animal{
    void sound(){
        System.out.println("dog barks");
    }
}
class cat extends Animal{
    void sound(){
        System.out.println("meow!!");
    }
}
class cow extends Animal{
    void sound(){
        System.out.println("Humba!!");
    }
}
public class poly{
public static void main(String[] args){
    // Animal d = new dog();
    // d.sound();
    // Animal c = new cat();
    // c.sound();

    Animal[] animals={new dog(),new cat(),new cow()};
    for(Animal a:animals){
        a.sound();
    }
}
}
// method overiding -> polymorphism kahte h bhai 
//dyanamic method dispatch -> parent class ka method ka referrence child class ke method 