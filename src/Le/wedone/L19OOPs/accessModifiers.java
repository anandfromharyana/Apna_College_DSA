package Le.wedone.L19OOPs;

public class accessModifiers {
    public static void main(String[] args) {
        instaaccount id = new instaaccount();
        String user = id.username;   // static keyword allows to use "username"
        System.out.println(user);

        String newpass = "kuch_bhi";
        id.Setpass(newpass);
        System.out.println(newpass);


    }
}


class instaaccount{
    public static String username = "anand_matana";
     private String password = "jake_follow_kro_phele";

    public   void Setpass(String set){
          password = set ;
    }

}
//  there we are using the encapsulation method
