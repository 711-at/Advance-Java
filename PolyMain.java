class Animal{
    String name;
    String sound;
    Animal(){
        this("","");

    }
    Animal(String name , String sound){
        this.name = name;
        this.sound = sound;
    }
    void getInfo(){
        System.out.println("Name = " +name);
        System.out.println("Sound = " +sound);
    }
    void getInfo(String name , String sound , int legs){
        System.out.println("Name = " +name);
        System.out.println("Sound = " +sound);
        System.out.println("Legs = " +legs);

    }
}
class cat extends Animal{

}
public class PolyMain{
    public static void main(String[]args){
    Animal a1 = new Animal("Horse","Hingg");
    a1.getInfo();
    a1.getInfo("Cat","Meow",4);

}
}