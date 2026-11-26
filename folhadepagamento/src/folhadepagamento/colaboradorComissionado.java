package folhadepagamento;

public class colaboradorComissionado extends Colaborador {

    private double valorVendas;
    private double percentualComissao;

    
    public colaboradorComissionado() {
        super(TipoColaborador.COMISSIONADO);
    }

    
    public double getValorVendas() {
        return valorVendas;
    }
    
    public void setValorVendas(double valorVendas) {
        this.valorVendas = valorVendas;
    }

    
    public double getPercentualComissao() {
        return percentualComissao;
    }
    
    public void setPercentualComissao(double percentualComissao) {
        this.percentualComissao = percentualComissao;
    }

    
    public double calcularComissao() {

        return valorVendas * percentualComissao / 100;
    }

    
    @Override
    public double calcularSalarioFinal() {
        return getSalarioBase() + calcularComissao();
    }

}
