/*class Animal{
    void eat(){
        System.out.println("eating...");
    }
    void sleep(){
        System.out.println("sleeping...");
    }
    void makesound(){
        System.out.println("making sound...");
    }
}
class Dog extends Animal{
    void bark(){
        System.out.println("barking...");
    }
    void makesound(){
        System.out.println("barking...");
    }
    void sleep(){
        System.out.println("dog sleeping...");
    }
}
public class inherit {
    public static void main(String[] args) {
        Dog d=new Dog();
        d.eat();
        d.sleep();
        d.bark();
        d.makesound();
    }
}*/

//Animal-> parent class /super class/base class.....(whose properties are inherited)
//Dog-> child class/sub class/derived class....(which inherits the properties of other class)
//extends keyword is used to inherit......

// types of inheritance

/*1. single inheritance
2. multilevel inheritance 
3. hierarchical inheritance
4. multiple inheritance (not supported in java)
5. hybrid inheritance (not supported in java)

1. single class ->
sub class is derived from the one super class...
EX:- ANIMAL->DOG.
    BMW->CAR.
    inheritence IS A relationship....
    Dog IS A animal.
2. multilevel inheritance ->

   sub class is derived from base class and derived from another derived class ...
   class A-> class B-> class C
   grand parent-> parent-> child.
   example := */

   /* class grandfather{
    void anger(){
        System.out.println("anger...");
    }
    void love(){
        System.out.println("love...");
    }
   }
    class father extends grandfather{
        void hardWorking(){
            System.out.println("hard working...");
        }
    }
    class son extends father{
        void optimistic(){
            System.out.println("optimistic...");
        }
    }
   
   public class inherit{
    public static void main(String[] args){
        son c=new son();
        c.anger();
        c.hardWorking();
        c.optimistic();
    }
   }
     */

    /*3. hierarchical inheritance ->
    more than one sub class is derived from one super class...
    class A-> class B
    class A-> class C
    ex:- vehicle -> car
        vehicle -> bus...
        */
      
      /* class vehicle{
        void start(){
            System.out.println("starting...");
        }
        void wheels(){
            System.out.println("wheels...");
        }
       }
       class car extends vehicle{
       }
       class bus extends vehicle{

       }
       public class inherit{
        public static void main(String[] args){
            car c=new car();
            c.start();
            c.wheels();
            bus b=new bus();
            b.start();
            b.wheels();
        }
       }
       */

      class Animal{
        void bark(){
            System.out.println("Animal is making sound...");
        }
      }
      class Dog extends Animal{
        void bark(){
            System.out.println("Dog is barking...");
        }
      }
      public class inherit{
        public static void main(String[] args){
           Animal a=new Dog();
          a.bark();
          a.makeSound();
          Dog d=(Dog)a;
          d.bark();
        }
      }
//   dog -> objecct banaya child class ka 
//   Animal-> refer ho rha parent class ..
// jis class ka refer hoga uska sara method call hoga ....
//exception-> in case of overidiing child class method will be executed ..-> (upcasting). 

