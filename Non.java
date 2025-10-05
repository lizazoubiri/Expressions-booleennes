public class Non implements ExpressionBooleenne {
    private ExpressionBooleenne expr;

    public Non(ExpressionBooleenne expr) {
        this.expr = expr;
    }

    @Override
    public boolean evalue() {
        return !expr.evalue();
    }

    @Override
    public void affiche() {
        System.out.print("NON(");
        expr.affiche();
        System.out.print(")");
    }
}
