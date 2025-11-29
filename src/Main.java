public class Main {
    public static void main(String[] args) {
        // პირველი დავალება
        int a = 1;

        while(a < 10){
            System.out.println(3 + "*" + a + "=" + (a*3));
            a++;
        }

        // მეორე დავალება
        String randomSentence = "ტესტირება";

        if(randomSentence.length() % 2 == 0){
            System.out.println("ლუწი");
        }else{
            System.out.println("კენტი");
        }

        // მესამე დავალება
        int[] masivi = {10,11,12,13,14,15,16,17};

        for(int i = 0; i < masivi.length; i++){
            if(i == 4) continue;
            System.out.println(masivi[i]);
        }
        // მეოთხე დავალება
        String example = "ავტომატიზაცია";
        String[] xmovnebi = {"ა", "ე", "ი", "ო", "უ"};
        int xmovnebisRaodenoba = 0;

        for(int i = 0; i < example.length(); i++){
            for(int j = 0; j < xmovnebi.length; j++){
                if(String.valueOf(example.charAt(i)).equals(xmovnebi[j])){
                    xmovnebisRaodenoba += 1;
                }
            }
        }
        System.out.println("ხმოვნების რაოდენობა: " + xmovnebisRaodenoba);


        // მეხუთე დავალება
        String magaliti = "პროგრამირება";
        int tanxmovnebisRaodenoba = 0;
        boolean arisXmovani = false;
        int i = 0;
        int j = 0;

        while(i < magaliti.length()){
            arisXmovani = false;
            j = 0;
            while(j < xmovnebi.length){

                if(String.valueOf(magaliti.charAt(i)).equals(xmovnebi[j])) {
                    arisXmovani = true;
                }
                j++;
            }

            if (!arisXmovani) {
                tanxmovnebisRaodenoba++;
            }
            i++;
        }

        System.out.println("თანხმოვნების რაოდენობა: " + tanxmovnebisRaodenoba);

    }
}