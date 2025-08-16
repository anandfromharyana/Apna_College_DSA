package Le.wedone.L19OOPs;

public class vores {
    public static void main(String[] args) {
//        carnivores cr = new carnivores() {
//            @Override
//            public void eat() {
//
//            }
//        };

    }
}

interface carnivores {
    void eat() ;
}

interface herbivore {
    void eat() ;

}


class beer implements carnivores , herbivore {
    public void eat(){
        System.out.println("eat non veg and veg");

    }

}