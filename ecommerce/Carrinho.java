import java.util.ArrayList;

public class Carrinho {
    private ArrayList<ItemCarrinho> itens;

    public Carrinho() {
        itens = new ArrayList<>();
    }

    public void adicionarProduto(Produto produto, int quantidade) {
        if (quantidade <= 0) {
            System.out.println("Quantidade invalida.");
            return;
        }

        if (quantidade > produto.getEstoque()) {
            System.out.println("Nao existe estoque suficiente.");
            return;
        }

        itens.add(new ItemCarrinho(produto, quantidade));
        System.out.println("Produto adicionado ao carrinho.");
    }

    public void removerProduto(int idProduto) {
        for (int i = 0; i < itens.size(); i++) {
            if (itens.get(i).getProduto().getId() == idProduto) {
                itens.remove(i);
                System.out.println("Produto removido.");
                return;
            }
        }

        System.out.println("Produto nao encontrado no carrinho.");
    }

    public ArrayList<ItemCarrinho> getItens() {
        return itens;
    }

    public boolean estaVazio() {
        return itens.isEmpty();
    }

    public void limpar() {
        itens.clear();
    }

    public double calcularTotal() {
        double total = 0;

        for (ItemCarrinho item : itens) {
            total += item.getSubtotal();
        }

        return total;
    }

    public void listarItens() {
        if (itens.isEmpty()) {
            System.out.println("Carrinho vazio.");
            return;
        }

        for (ItemCarrinho item : itens) {
            System.out.println(item);
        }

        System.out.println("Total: " + calcularTotal() + " CVE");
    }
}
