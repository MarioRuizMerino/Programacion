package clases;

public enum Estado {

    INTACTA, ARDIENDO, CALCINADA;

    @Override
    public String toString() {
        return switch(this){
            case INTACTA ->  " ";
            case ARDIENDO -> "*";
            case CALCINADA -> "#";
        };
    }
}
