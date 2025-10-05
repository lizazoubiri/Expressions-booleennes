public class OperateurOu implements OperateurBinaire {
    @Override
    public boolean applique(boolean e1, boolean e2) {
        return e1 || e2;
    }

    @Override
    public String getName() {
        return "OU";
    }
}
