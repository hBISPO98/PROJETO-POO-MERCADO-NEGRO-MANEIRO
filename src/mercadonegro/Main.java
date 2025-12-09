package mercadonegro;

public class Main {

    public static void main(String[] args) {
        
        Produto ossada = new Produto("Ossada de Boi", 10.00);
        Produto pata = new Produto("Pata de Goblin", 50.00);
        Produto presas = new Produto("Presas de Lobo", 11.00);
        Produto cabeca = new Produto("Cabeça de Ave", 40.00);
        Produto macapooi = new Produto("Maça Pooi", 5.00);
        Produto macavenenada = new Produto("Maça Envenenada", 20.00);

        System.out.println("--- Testes de Cálculo do Carrinho ---");

        // --- TESTE 1 --- 
        Carrinho carrinho1 = new Carrinho();
        carrinho1.adicionarItem(new ItemCarrinho(presas, 3));
        carrinho1.adicionarItem(new ItemCarrinho(macavenenada, 5));
        carrinho1.adicionarItem(new ItemCarrinho(cabeca, 9));
        carrinho1.adicionarCupom(new Cupom("Maça Envenenada", 5));
        
        double total1 = carrinho1.calcularTotal();
        System.out.printf("Teste 1: Total Esperado: R$ 488,00 | Resultado: R$ %.2f\n", total1); 
        
        // --- TESTE 2 --- 
        Carrinho carrinho2 = new Carrinho();
        carrinho2.adicionarItem(new ItemCarrinho(ossada, 15));
        carrinho2.adicionarItem(new ItemCarrinho(pata, 6));
        carrinho2.adicionarItem(new ItemCarrinho(macapooi, 11));
        carrinho2.adicionarItem(new ItemCarrinho(macavenenada, 8));
        carrinho2.adicionarCupom(new Cupom("Pata de Goblin", 9));
        carrinho2.adicionarCupom(new Cupom("Ossada de Boi", 5));
        
        double total2 = carrinho2.calcularTotal();
        System.out.printf("Teste 2: Total Esperado: R$ 630,50 | Resultado: R$ %.2f\n", total2);
        
        // --- TESTE 3 --- 
        Carrinho carrinho3 = new Carrinho();
        carrinho3.adicionarItem(new ItemCarrinho(ossada, 2));
        carrinho3.adicionarItem(new ItemCarrinho(pata, 3));
        carrinho3.adicionarItem(new ItemCarrinho(cabeca, 5));
        carrinho3.adicionarItem(new ItemCarrinho(presas, 4));
        carrinho3.adicionarItem(new ItemCarrinho(macavenenada, 15));
        carrinho3.adicionarItem(new ItemCarrinho(macapooi, 11));
        carrinho3.adicionarCupom(new Cupom("Ossada de Boi", 40));
        carrinho3.adicionarCupom(new Cupom("Cabeça de Ave", 30));
        carrinho3.adicionarCupom(new Cupom("Maça Envenenada", 50));

        double total3 = carrinho3.calcularTotal();
        System.out.printf("Teste 3: Total Esperado: R$ 551,00 | Resultado: R$ %.2f\n", total3);
    }
}
