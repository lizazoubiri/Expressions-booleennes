public class Variable implements ExpressionBooleenne {
    private boolean valeur;

    public Variable(boolean valeur) {
        this.valeur = valeur;
    }

    public void setValeur(boolean valeur) {
        this.valeur = valeur;
    }

    @Override
    public boolean evalue() {
        return valeur;
    }

    @Override
    public void affiche() {
        System.out.print(valeur ? "VRAI" : "FAUX");
    }
}
