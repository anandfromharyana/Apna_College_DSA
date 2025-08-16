package Le.wedone.L17Strings;

public class Charat {
    public static void main(String[] args) {
        String full = Concatnation.main(args);

        for (int i = 0 ; i <full.length() ; i++){
            System.out.println(full.charAt(i));
        }

    }
}
