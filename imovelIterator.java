import java.util.List;

public class ImovelIterator implements Iterator {
    private List<Imovel> imoveis;
    private int posicao = 0;

    public ImovelIterator(List<Imovel> imoveis) {
        this.imoveis = imoveis;
    }

    @Override
    public boolean hasNext() {
        return posicao < imoveis.size();
    }

    @Override
    public Object next() {
        if (this.hasNext()) {
            return imoveis.get(posicao++);
        }
        return null;
    }
}
