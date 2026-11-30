import java.util.Iterator;
import java.util.NoSuchElementException;

class Objednavka implements Iterable<Napoj> {
    private Napoj[] runda;
    private int pocetNapoju = 0;

    public Objednavka(int kapacitaStolu) {
        this.runda = new Napoj[kapacitaStolu];
    }

    public void objednej(Napoj napoj) {
        if (pocetNapoju < runda.length) {
            runda[pocetNapoju++] = napoj;
        }
    }

    @Override
    public Iterator<Napoj> iterator() {
        return new AlkoholickyIterator();
    }

    private class AlkoholickyIterator implements Iterator<Napoj> {
        private int index = 0;

        public AlkoholickyIterator() {
            posunNaDalsiAlkoholicky();
        }

        private void posunNaDalsiAlkoholicky() {
            while (index < pocetNapoju && !runda[index].jeAlkoholicky) {
                index++;
            }
        }

        @Override
        public boolean hasNext() {
            return index < pocetNapoju;
        }

        @Override
        public Napoj next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            Napoj napoj = runda[index++];
            posunNaDalsiAlkoholicky();
            return napoj;
        }
    }
}