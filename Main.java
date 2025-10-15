public class Main {
    public static void main(String[] args) {
        // Criação da coleção de imóveis
        Imobiliaria imobiliaria = new Imobiliaria();

        imobiliaria.adicionarImovel(new Imovel("Casa", "Rua das Flores, 123", 450000));
        imobiliaria.adicionarImovel(new Imovel("Apartamento", "Av. Paulista, 2000", 750000));
        imobiliaria.adicionarImovel(new Imovel("Terreno", "Rua dos Pinheiros, 99", 250000));

        // Criação do iterador
        Iterator iterator = imobiliaria.createIterator();

        System.out.println(" Lista de Imóveis disponíveis:");
        while (iterator.hasNext()) {
            Imovel imovel = (Imovel) iterator.next();
            System.out.println("-> " + imovel);
        }
    }
}
