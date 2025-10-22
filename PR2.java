public class PR2 {
    public static void main(String[] args) {
        int[] pole = {1,0,2,0,5,6,0};
        int poc = 0;
       for(int cislo:pole){

           if (cislo==0){
               poc++;
           }
       }
        System.out.println("0 je tam "+poc+"x");



    }
}
