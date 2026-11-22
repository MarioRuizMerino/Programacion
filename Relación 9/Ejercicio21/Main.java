public class Main {
    public static void main(String[] args) {
        String[] vector;
        int temp;

        try {

            System.out.print("Introduzca el número total de nombres de reyes: ");
            temp = Integer.parseInt(System.console().readLine());
            vector = new String[temp];
            System.out.println("Vaya introduciendo los nombres de los reyes y pulsando INTRO.");

            for (int i = 0; i < vector.length; i++) {
                vector[i] = System.console().readLine();
            }

            System.out.println("\n\nLos reyes introducidos son:");
            for (int i = 0; i < vector.length; i++) {

                System.out.printf("%s %do\n", vector[i], test(vector, i));

            }


        }catch(NumberFormatException nme){
            System.out.println("**ERROR: Tienes que introducir un número entero");
        }
    }

    private static int test(String[] vector, int temp1){
        int num = 0;
        int temp = 0;
        temp1++;

        while (temp != temp1){
            if(vector[temp].equals(vector[temp1-1])){
                num++;
            }
            temp++;
        }

        return num;
    }

}
