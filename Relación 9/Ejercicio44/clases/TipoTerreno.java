package clases;

public enum TipoTerreno {

    ARBOL, MATORRAL, AGUA, CORTAFUEGOS, ROCA;

    public int combustible() {
        return switch(this) {
            case ARBOL      -> 3 ;
            case MATORRAL   -> 1 ;
            default         -> 0 ;
        } ;
    }

    @Override
    public String toString() {
        return switch(this){
            case ARBOL -> "T";
            case MATORRAL -> "m";
            case AGUA -> "a";
            case CORTAFUEGOS -> "~";
            case ROCA -> "^";
        };
    }
}
