package Test_30_11;

public class Napoj {
    String jmeno;
    boolean jeAlkoholicky;

    public Napoj() {
        this.jmeno = "";
        this.jeAlkoholicky = false;
    }

    @Override
    public String toString() {
        return "Napoj{" +
                "jmeno='" + jmeno + '\'' +
                ", jeAlkoholicky=" + jeAlkoholicky +
                '}';
    }
}
