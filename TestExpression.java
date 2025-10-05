public class TestExpression {
    public static void main(String[] args) {
        Variable v = new Variable(true);

        ExpressionBooleenne e = new ExpressionBinaire(
                new Non(v),
                new OperateurOu(),
                Constante.FAUX);

        e.affiche();
        System.out.println();
        System.out.println(e.evalue());

        v.setValeur(false);
        System.out.println(e.evalue());
        System.out.println(v.evalue());

        // lehwayaj i rnigh nekkini
        System.out.println(new Non(Constante.VRAI).evalue());
        System.out.println(v.evalue());
        v.affiche();
        System.out.println();

        System.out.println(Constante.VRAI.evalue());
    }
}
