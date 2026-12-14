// what is inner class
//      Inner class is define as any java class which is defined inside another class.
// type of inner class so there are four types of inner class
class Outerclass {
    static int value = 100;
    String name = "Outerclass";

    class innerclass {
        public void execute(){
            System.out.println("Inner Class is execute" + value);
////            and also i my access the static variable
//            System.out.println("Outer class variable " + value);
        }
    }
}
class Outerclass01{
    public void outermethod(){
        int localvariable = 200;

        class localInnerclass{
            void display(){
                System.out.println("local variable = " + localvariable);
            }
        }
        localInnerclass apple = new localInnerclass();
        apple.display(); // output of local variable
    }
}
//  Anonymous inner class
interface Sample{
    public void execute();
}
public class Day23_innerClass {
    public static void main(String[] args) {
//        Outerclass.innerclass apple = new Outerclass.innerclass();
//        apple.execute();
        Outerclass01 banana = new Outerclass01();
        banana.outermethod();
        Sample Apple = new Sample() {
            @Override
            public void execute() {
                System.out.println("yes i did run and i am from anonymous inner class");
            }
        };
        Apple.execute();
    }
}
