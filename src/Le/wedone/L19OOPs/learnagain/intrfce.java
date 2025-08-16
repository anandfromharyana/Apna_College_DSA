package Le.wedone.L19OOPs.learnagain;

public class intrfce {

    public static void main(String[] args) {
        a obj = new a() {
            @Override
            public void geet() {
                System.out.println("getter");
            }

            @Override
            public void show() {
                System.out.println("shoer");
            }
        };

        obj.geet();

    }
}


 interface a{
     void geet();
     void show();
 }