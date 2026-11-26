package folhadepagamento;

public class Colaborador {

    private int matricula;
    private String nome;
    private double salarioBase = 2000;
    private final TipoColaborador tipo;

    protected Colaborador(TipoColaborador tipo) {
        this.tipo = tipo;
    }

    public TipoColaborador getTipo() {
        return tipo;
    }

    //Getter - Criar getter para mostrar para o usuário
    public int getMatricula() {
        return matricula;
    }

    //Setter - Settar o valor da variável
    public void setMatricula(int matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    //polimorfismo
    public double calcularSalarioFinal() {

        return salarioBase;

    }

}
