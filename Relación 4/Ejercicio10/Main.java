public class Main {
    public static void main(String[] args) {

        System.out.println("Introduce 10 números enteros:");

        int num;
        int pos = 0;
        int neg = 0;

        for(int i = 0; i < 10; i++){
            num = Integer.parseInt(System.console().readLine());

            if(num > 0 || num == 0){
                pos++;
            } else {
                neg++;
            }
        }

        System.out.printf("Has introducido %d positivos y %d negativos", pos, neg);

    }
}
