import java.util.ArrayList;
import java.util.List;

public class Imobiliaria implements Aggregate {
    private List<Imovel> imoveis = new ArrayList<>();

    public void adicionarImovel(Imovel imovel) {
        imoveis.add(imovel);
    }

    public void removerImovel(Imovel imovel) {
        imoveis.remove(imovel);
    }

    @Override
    public Iterator createIterator() {
        return new ImovelIterator(imoveis);
    }
}
