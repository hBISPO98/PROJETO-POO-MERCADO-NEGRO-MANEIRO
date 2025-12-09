package mercadonegro;

import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    
    private List<ItemCarrinho> itens = new ArrayList<>();
    private List<Cupom> cupons = new ArrayList<>();

    public void adicionarItem(ItemCarrinho item) {
        this.itens.add(item);
    }

    public void adicionarCupom(Cupom cupom) {
        this.cupons.add(cupom);
    }
    
    public double calcularTotal() {
        double totalComDesconto = 0.0;

        for (ItemCarrinho item : itens) {
            double subtotalItem = item.getProduto().getPrecoUnitario() * item.getQuantidade();
            double descontoAplicado = 0.0;
            
            for (Cupom cupom : cupons) {
                if (item.getProduto().getNome().equals(cupom.getNomeProduto())) {
                    descontoAplicado = subtotalItem * cupom.getPercentualDesconto();
                    break; 
                }
            }
            totalComDesconto += (subtotalItem - descontoAplicado);
        }

        return totalComDesconto;
    }
}