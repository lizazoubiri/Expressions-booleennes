public class Constante extends Variable {
    public static final Constante VRAI = new Constante(true);
    public static final Constante FAUX = new Constante(false);

    private Constante(boolean valeur) {
        super(valeur);
    }
}
