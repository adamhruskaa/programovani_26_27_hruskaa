package Test_30_11;

public class Stul implements Iterable<Napoj> {
    public static void main (String[] args) {
        Stul stul = new Stul();
        Objednavka objednavka = new Objednavka(2);
        
        Napoj napoj1 = new Napoj();
        napoj1.jmeno = "Pivo";
        napoj1.jeAlkoholicky = true;

        Napoj napoj2 = new Napoj();
        napoj2.jmeno = "cola";
        napoj2.jeAlkoholicky = false;

        objednavka.objednej(napoj1);
        objednavka.objednej(napoj2);

        
        Iterator<Objednavka> objednavkaIterator = objednavka.iterator();
        while(objednavkaIterator.hasNext()) {
            System.out.println(objednavkaIterator.next());
        }
    }
}
