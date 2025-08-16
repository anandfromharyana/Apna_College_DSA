package Le.wedone.L19OOPs;

  class Inheritance {  // public
    public static void main(String[] args) {
//        Fish shark = new Fish();
//        shark.eat();
        animal an = new Fish();
//        an.eats(); // can not done
        animal af = new animal();
        af.eat();

    }
}
// base class
class animal{
    String color ;

    public void eat() {
        System.out.println("eats everthings");
   }

   public void breathe() {
        System.out.println("breathe");
   }
}

// derived class
class Fish extends animal{
    public void eats(){
        System.out.println("eats aata");
    }
    int fins;
    void swim(){
        System.out.println("pani ki rani");
    }

}