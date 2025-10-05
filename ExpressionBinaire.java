public class ExpressionBinaire implements ExpressionBooleenne {
    private ExpressionBooleenne gauche;
    private ExpressionBooleenne droite;
    private OperateurBinaire operateur;

    public ExpressionBinaire(ExpressionBooleenne gauche, OperateurBinaire operateur, ExpressionBooleenne droite) {
        this.gauche = gauche;
        this.operateur = operateur;
        this.droite = droite;
    }

    @Override
    public boolean evalue() {
        return operateur.applique(gauche.evalue(), droite.evalue());
    }

    @Override
    public void affiche() {
        System.out.print("(");
        gauche.affiche();
        System.out.print(" " + operateur.getName() + " ");
        droite.affiche();
        System.out.print(")");
    }
}
