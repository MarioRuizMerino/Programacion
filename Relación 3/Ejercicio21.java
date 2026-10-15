public class Ejercicio21 {
    public static final float IVAG = .21f;
    public static final float IVAR = .1f;
    public static final float IVASR = .04f;
    public static final float MITAD = .5f;
    public static final float EU5 = 5f;
    public static final float DE5 = .05f;
    public static void main(String[] args) {
        System.out.print("Introduzca la base imponible: ");
        float precio = Float.parseFloat(System.console().readLine());
        System.out.print("Introduzca el tipo de IVA (general, reducido o superreducido): ");
        String iva = System.console().readLine();
        System.out.print("Introduzca el código promocional (nopro, mitad, meno5 o 5proc): ");
        String desc = System.console().readLine();

        float ivat = 0;
        float desct = 0;
        if (iva.equalsIgnoreCase("general")) {
            ivat = IVAG;
        } else if (iva.equalsIgnoreCase("reducido")) {
            ivat = IVAR;
        } else if (iva.equalsIgnoreCase("superreducido")) {
            ivat = IVASR;
        }

        if (desc.equalsIgnoreCase("mitad")) {
            desct = MITAD;
        } else if (desc.equalsIgnoreCase("meno5")) {
            desct = EU5;
        } else if (desc.equalsIgnoreCase("5porc")) {
            desct = DE5;
        }

        float soloIva = precio*ivat;
        float precioIva = precio*ivat+precio;

        System.out.printf("Base imponible \t %-5.2f\n",precio);
        System.out.printf("IVA (%.2f%%) \t %-5.2f\n",ivat*100, soloIva);
        System.out.printf("Precio con IVA \t %-5.2f\n", precioIva);
        System.out.printf("Cod. promo. (%s) \t %-5.2f\n",desc, -((precioIva)*desct));
        System.out.printf("\033[1mTOTAL: \t %-5.2f\033[0m\n", precioIva-((precioIva)*desct));

    }
}
