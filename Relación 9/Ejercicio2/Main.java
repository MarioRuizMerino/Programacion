public class Main {
    public static void main(String[] args) {
        char[] valores = new char[12];
        valores[0] = 'a';
        valores[1] = 'x';
        valores[4] = '@';
        valores[6] = ' ';
        valores[8] = '+';
        valores[9] = 'Q';

        for (int i = 0; i < valores.length; i++) {
            System.out.printf("%s ", valores[i]);
        }
    }
}
