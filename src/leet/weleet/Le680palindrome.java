package leet.weleet;

import java.util.Stack;

public class Le680palindrome {


    public static String pal(String str ){

        String rts = new String();
        Stack<Character> s = new Stack<>();

        for (int i = 0 ; i <str.length();i++){
            s.push(str.charAt(i));
        }

        for (int i = 0 ; !s.isEmpty();i++){
           rts= rts +s.peek();
           s.pop()  ;

        }

        return rts;

    }

    public static boolean validPalindrome(String str) {

        for (int i = 0 ; i < str.length();i++){
            String tr = str.replaceFirst(str.charAt(i)+"","") ;
            String fr =pal(tr);
            if (tr.equals(fr)){
                System.out.println(tr);
                    return true;
            }
        }

        return  false ;

    }
    public static void main(String[] args) {
        String s = "fbpeusbqtwfdknryiphdboswzcckirmpxogobegmattvqmfrqcwyfbeykdtdsmzucsdotvapbzejobficllwsfzbmoqmkvcchowxgbhfbxydngxfhjgwdcwbnniqvnpclvgqpipoenbcriyrgqfvnmzkldkpikkknlzpiatsdddxzftivnebropbedfqndvjnrervxhlschmzntkykovxjbxyyjzclpegkzliitvdznndnydchxeynqkhbltsefapmzqoacizdcgvorrbwuxfigmnrufojaojhvepqltxkznkyyweyfuyfiedisixfiwkamdqsdyadoetumvefenfptmnjlddrmwpmjcndossrvhroedsrokzfjgsvjmxushokavvkbqglfzadlcsicizydcnjjzxzlqjtfofszauyqiteqlxhjszgemiwlymmjbpdwhdrotanjwgkaiznpscddsqpuoaugqggvkilgptsmpqhndcqsowhmcnyeyoeqwcalmzhhgnnwxtzfllyukitbttdwtselgqvdqmjuamxcvnesuioshewwhdpddrphwpkhplnxwvjysldvkrqhjlbitdwrxedhdxosuxuhnzbjrvzogetjwwvltvhvbzsyncjgemybtqynvphrvhwmtxcgecdztevqfoaweqxkpigfaysrhfhvemhivtuxnceaozrpdusicmmwkeqeimppudirboqfsnloyckdcdyoaaxquvhzqhpdgwzohizwvdaigbtshhzaeoufkytbyoztmgxjejresftmrbtyzlzgxwjhvkzxrijlaqaqsavjebosqisdywclyuqcmtatrbvtnwvbkwctrghzvsmgobqnpbxcnrzgthahmvprurfmexixmfgnkxeeeifbzroeixdowdfupbujqvyazwkvdxcuypehjhcycrhrihyzpfcvmlwtucdrjzrkacrpnyvektfnuvimoquelxhiabcjpzcbkkbczpjcbaihxleuqomivunftkevynprcakrzjrdcutwlmvcfpzyhirhrcychjhepyucxdvkwzayvqjubpufdwodxieorzbfieeexkngfmxixemfrurpvmhahtgzrncxbpnqbogmsvzhgrtcwkbvwntvbrtatmcquylcwydsiqsobejvasqaqaljirxzkvhjwxgzlzytbrmtfserjejxgmtzoybtykfuoeazhhstbgiadvwzihozwgdphqzhvuqxaaoydcdkcyolnsfqobriduppmieqekwmmcisudprzoaecnxutvihmevhfhrsyafgipkxqewaofqvetzdcegcxtmwhvrhpvnyqtbymegjcnyszbvhvtlvwwjtegozvrjbznhuxusoxdhdexrwdtibljhqrkvdlsyjvwxnlphkpwhprddpdhwwehsoiusenvcxmaujmqdvqglestwdtntbtikuyllfztxwnnghhzmlacwqeoyeyncmhwosqcdnhqpmstpglikvggqguaoupqsddcspnziakgwjnatordhwdpbjmmylwimegzsjhxlqetiqyuazsfoftjqlzxzjjncdyziciscldazflgqbkvvakohsuxmjvsgjfzkorsdeorhvrssodncjmpwmrddljnmtpfnefevmuteodaydsqdmakwifxisideifyufyewyyknzkxtlqpevhjoajofurnmgifxuwbrrovgcdzicaoqzmpafestlbhkqnyexhcdyndnnzdvtiilzkgeplczjyyxbjxvokyktnzmhcslhxvrernjvdnqfdebporbenvitfzxdddstaipzlnkkkipkdlkzmnvfqgryircbneopipqgvlcpnvqinnbwcdwgjhfxgndyxbfhbgxwohccvkmqombzfswllcifbojezbpavtodscuzmsdtdkyebfywcqrfmqvttamgebogoxpmrikcczwsobdhpiyrnkdfwtqbsuepbf";
//         String s = "aba";
        System.out.println(validPalindrome(s));
    }
}



//
//int l = s.length();
//        for (int i = 0 ; i < l;i++){
//String str =  s.substring(0,i) + s.substring(i+1,l );
//String rts = "";
//
//int tl = (str.length())/2 ;
//            for (int j = 0 ; j <= tl  ;j++ ){
//                System.out.println(str.charAt(j)+" "+tl+" " +str.charAt(tl));
//                tl--;
//                if (str.charAt(j)==str.charAt(tl)){
//                    System.out.println(str.charAt(j)+" "+j+" " +str.charAt(tl));
////                    return true;
//                }
//                System.out.println(str.charAt(i)+" "+tl+" " +str.charAt(tl));

//            }

//            for (int j = str.length()-1 ; j >= 0  ; j--){
//               rts = rts+str.charAt(j);
//
//            }
//            System.out.println(str);
//            System.out.println(rts);
//            System.out.println();
//
//            if (str.equals(rts) ){
//                return true;
//            }

//        }
