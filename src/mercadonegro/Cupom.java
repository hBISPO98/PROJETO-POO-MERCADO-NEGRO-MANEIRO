package mercadonegro;

public class Cupom {
    
    private String nomeProduto;
    private double percentualDesconto;
    
    public Cupom(String nomeProduto, double percentualDesconto) {
        this.nomeProduto = nomeProduto;
        this.percentualDesconto = percentualDesconto / 100.0; 
    }
    
    public String getNomeProduto() {
        return nomeProduto;
    }
    
    public double getPercentualDesconto() {
        return percentualDesconto;
    }
}