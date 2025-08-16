package leet.problems





fun mostwords( sentences: Array<String> ) : Int {
    var x = 0

    for (i in 0..sentences.size-1 ){
        var temp = 0
        var str = sentences[i]

        for (j in 0.. str.length-1){

            if (sentences[i].toCharArray().get(j) == ' '){
                temp++

            }
        }
        x = Math.max(x,temp )

    }

    return x;
}

fun main() {

}