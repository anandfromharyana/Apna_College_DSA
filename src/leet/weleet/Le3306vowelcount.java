package leet.weleet;

import java.util.HashMap;
import java.util.HashSet;
import java.util.TreeMap;

public class Le3306vowelcount {


    public static long countOfSubstrings(String word, int k) {

        long ans = 0 ;

        HashMap<String,Integer> hashMap = new HashMap<>();


        for (int i = 0; i <= word.length(); i++) {

            for (int j = i+1; j <= word.length(); j++) {
                String temp = word.substring(i,j);
                if (temp.length() >= 5+k ){

                    if (temp.contains("a") && temp.contains("e")&& temp.contains("i")&& temp.contains("o")&& temp.contains("u")){

                        hashMap.put(temp,hashMap.getOrDefault(temp,0)+1);
                    }

                }

            }
        }

        for (String str : hashMap.keySet()){

            TreeMap<Character,Integer> temp = new TreeMap<>();

            for (int i = 0 ; i < str.length();i++){
                char c = str.charAt(i);
                temp.put(c,temp.getOrDefault(c,0)+1);
            }
            int a = temp.get('a') ;
            int e = temp.get('e') ;
            int i = temp.get('i') ;
            int o = temp.get('o') ;
            int u = temp.get('u') ;

            int sum = a + e + i + o + u ;
            int n = str.length();

            if (n - sum == k){
                ans = ans + hashMap.get(str);
//                System.out.println(temp);
            }


        }
      //  System.out.println(hashMap);

        return ans;
    }


    public static void main(String[] args) {
//        String word = "ieaouqqieaouqq" ;
//       int k = 1 ;

       String word = "baiidoadceubddcbuuuoeuedebidododaoobauaociecbbaaedueouoaiiddaeiooobcabbiuudceccaubbobacbuuioabiaubuedicccbuudeuoooeaocobdobdbooccdeoaciucddcoieoiuacudoaaboiaiciabaocaaaccidbuaiciocbecubuaiiaeboiecioidiiiiducacbduouaooduaudibcieoibdcdebdicaeocbouooiuiduucbieaaacaodboucbiduadaceiacecccbaiaoadcoeubeiiaibeecuboacobcubduacbuiaobouceuibouaoibeduuaaueidabcoidbiiueeeiaecbbeuecocacubecdiodeoaoeccuibdboboaeuoduuuebcdedaeaubiuddeeiiaoauuiieociadbcidieuuebbdbcciiccdeubudcbecoieeuiauooibabdoooduibeiacdccidiaebaudaiioeeicdbeeaiaidebbdcbuaidcbadaicoocoaaobbobdeieeiiieicoudieaauebaoedbecdbuocoudaeiibiioedaacidadaiiabddcauueibbduueaocdaoeiaeceoiibucieideaauobbudobecbocueaeiieeiacoadiuudcaoeidoeiddaiiiioeeiebdbdubobcbeouideabbeiuabeuobabedddceooocbudceaeoecbeciuuoocaiiuieodeiuuouidboeuioadoboaiaeaeebbcdbcoaadoadciiioiebicaoodouiuibecuuboeaecedeiubududuoiebdoidbiacadudiiieboeduuuiuuaueuoeeabcaeceucacaaeoaubeuoodiucidoidaaddbuaeeaucaiabeebucedddccuaiaubidoduocoeeiiuoieodudoaddbobeidcauaiobbuiccubcibdiaeoaiocedccooauueducbdbabdeodaaaeoieaicbaeibiuoueiieaebiucdaooiabuobiebaoiecoebouueueuieeiciiioeaiideceueobdcbuocaicoaoibooccoudbceaeucocbidouiddubaodeccoocubicbbaciodeeooiabdeuoiuuaoooiboidoodecdbcdbidbaciueibouuuiaidbdueaudeaeeeeiebceduabceedddedabcaobdaidudceaoabebobcdeiceaccecubiducoiadbdaacebiaididbboedouuuiiiiaoaiduaeaboaiaibbeecoccodbeddueacbioeebdeddaocacbdaaoaciaeaeuboidiebauucoebeaiidibaocieaboeadbdueiuueaduceaduadauaceaiucibadeeuaiedaiodbiuddcbcodaoodcoeiuebdiceucaddouoocodbbacdiceoibdaoeooboboobuibbaeiddbeubecacidcdubciaiibbccaecuubboucibaacceicebaccbaocucucbedcedcadcdeoaeeaiubaoacbobuciibcddeaaeeeouaoccacduiidaeuaebbdioieuabeoiuouieedoeciuoicicuudcuuuecbiibadbicoeeciuedcdibciuoeodbecaaadbcoodaububaoueubeadeddoaocceoaeccuduceoudeioicuauoecuaeccuibeiebooaucoiaabeebuecceeocaeccoaadeabueadccuaubdodbbcibuaiooecuceabecacbdecdcbcbddodcecueudecodieibdcoeaidaodbaaububebacciibdbcbeeaeoedbeudoabedoddooebeucoebaaaeiiuceduuueabduibbeddibocbiiiauocadeddciiceuaoaeiudaacidaaudubdobieuaiuoabacdeiadedubuduuauuaoucaaiobeoedbcbcobeebuuouebeboudiaoaoaccoouacaiibecciuabuuaabiocdcioibuioodbbbbdbboauebiodcaaiduuoubbeouaiddbiieuuueoiiudbciiiedaaeuoouiceboaieucaidaeoboabaacadooabedideddccbicuuaiceedddbcbdeuaadbcuacodibudeaeiebuouidbduucabuacuabbceooceouedeibccacbuedieaiieibubeeuodcdbbddoiudaiaducdidecouoicceeeuuuabbabeodcdiiiouddcddaaucdeoacidcbeibioadadicocbeioeoaibuddoccbidaaebacdebuuucadccdoibuduuuodoueabeuioduucbceccbeouicbbabibaddiaidcaododbadoeeobidicubuoaciaudcebioaciboioboideiucodaiducaceuoiodaiacbadaaddooucoieocococaccucdcoiaoacoeiidbeduueaibouaebcbeabaoeudbdoccecoueaiciiebbidcdudiiobaeuidoeaudoabdubooacbbcoeuouibceiaciiduodiecdcicobicuabuoaaaeidauueoiaooueiecbicoiuuudiiuudiedcdibodeeaiuuuccubcocdieaibicoueeucciaaebdbecuuiibuueooebudubuiiuaaobeoeibuuuodcoeoeoiooacabobuciueeaiodoabuauaddcaicobeouebiadeecoocceauocudeceeddadcauicadbdiuiciaaceecuiuacaeaeiecacdbdbicuuoubucddobeoeaeeubdbobibecedbubduaoeboeoodiiuduaccbdiccouocbdbauccbeobocicuuudcdouabuoucecbuiodaadcabocodaedabdoecdebeaudoiibebbbobodouioeeibicbdoibaudobiuaucacuccodeddideaciuaoaeeouadeaiaiaebdaedaoueidiaboieuebuboeieicociiioaciodbibbueedoacoeiioibiecocddoaeuiuaueaouaibcdciaioiucaaeabeudouduioaoccadbcadeeuueiaaiiuoecdbdcoccooebdecceouedcidcoeducicbabuoucdoibicbueicoduaicaoiicubbudaaaiieiecbdaeddocbaiocddoediubiabaudicciaidbbuebuocaabiodeduubedbciaadduebbbaiuodeduuadaidciobacdibeeauueouaaodbcoideooebcbddducaeeobudducubcdcocibebaacbebceuouiucoceoduobicucuaceuoedidbiedaiiibbcocbaeouadoeduaidaedodudiebdubiaubiddbebidddieedcueeoiuabuacaccoauiddaddiddiadduceaauouioedeabbuadiiiooioebaaedauididciobbdiacicueeoabecbdececaecaaidcioddouaobuuucdaidbaueacduiobadidueiioibdacaeadceucdeacucoocudbcaddoioiciddedebeuuuoddibiabdbicudauddouoccdbcodcibiduibaociiueubaduubdcuebdeubueedciocdccecouuuiooicocdauabdedebadabcdedueccbiuidocouoboeaaibbuiioccebeadobaueudeeaaaodiieieoceoibccboubaubbdubcbduebdabboodeicbebicueiecdaiubeoaoaeeecaaeceaaeddceudadeoadiiboacaecuabbbiiioabuiudociceoaubiieueiodadcbouudeiadeuouabbeeodbeeuaodiacadecbcedbbducdcuiiadueudoadeeeaiodoobobidcuubbouadcebcdidebiudbiuucoodbauacbueodcdceebeddceiuaccddoobabeobaiebdobbcbdiabaaidocudbuucbabcodieacuciecciebcucuddbaoabbobubeabiedbbcbouudciccuobaaebcucaiiibdduaooeboauoibbeudduceidodddaeuuiodbeoubecbiudoebiecdebauuebaacdaaoubiaueoacueuccuoaduboubodiudddadbaeeuauudcbeobuaobacdaeaeeeuuiiubaidociucedboouabcbciiocaoaoacaciboiieaoucieiieiciiocduioeeeeaducaiudcaaicebddccbecaodbbdbidbdebbiidbaddecdudadeudubbboaabdaiabbdeaodacbiuccabcidocedicuicucdeoibedocdoieuaabcauaaeaadcdbcoiedbubdbbecbbcicoiaedbuiaadobucoabocaoauubuuccbeeoeoibcdeddeueieabdcicbccuuocbdudcubbueacuaeiucicoccoeaabubbiiieaeooaboabuuicucudoedbbuuoduibueudiocicicbodcabbdecdabcbduobudbdaedeuucouaeiibcbceioeedocoiuieeobaoiiaoaouebdodoacdodabuabbeiioceauoaoeccouiueideaoubbeuieuucaicaaabeucoacdduiibbbcaoeodcauoabibeabdiabbcieuccdoauediuieedoubueucccboeobioaiiuuaoadaeoioaucbccaudubduuooduoedubbieiecaiiioabboobdoouiabucieeedoedaedebieeioudaeoaidudoibdoicbaboeeebuabuieeobcuddabaoeuadaeobaace" ;
       int k = 2504 ;
        System.out.println(countOfSubstrings(word,k));
    }
}


// // HashMap<String,Integer> hm = new HashMap<>();
//        HashSet<String> hs = new HashSet<>();
//
//
//        for (int i = 0; i < word.length()-k-5+1   ; i++) {
//
//            String temp = word.substring(i,i+k+5 );
//
//          //  System.out.println(temp);
////            for (int j  = i+1  ; j < word.length()-5-k ;j++){
////                String temp = word.substring(i,j+k+5);
////                if (temp.contains("a") && temp.contains("e") && temp.contains("i") && temp.contains("o") && temp.contains("u")  ){
////                    hs.add(temp);
////                    ans++;
////                }
////            }
//
//            if (temp.contains("a") && temp.contains("e") && temp.contains("i") && temp.contains("o") && temp.contains("u")  ){
//                hs.add(temp);
//                ans++;
//            }
//
//        }
//      //  System.out.println(hs);