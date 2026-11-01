import clases.Ameba;

public class Main {
    public static void main(String[] args) {

        Ameba ameba1 = new Ameba();
        Ameba ameba2 = new Ameba();

        ameba1.comer(2);
        System.out.println(ameba1);

        ameba2.comer(4);
        System.out.println(ameba2);

        ameba1.comer(ameba2);
        System.out.println(ameba1);
        System.out.println(ameba2);

        ameba2.comer(3);
        System.out.println(ameba2);

    }
}
