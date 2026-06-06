public class Colaborador {

    private String registro;
    private String nome;
    private String tipo;
    private double salario;

    public Colaborador(String registro, String nome, String tipo, double salario) {
        this.registro = registro;
        this.nome = nome;
        this.tipo = tipo;
        this.salario = salario;
    }

    public String getRegistro() {
        return registro;
    }

    public String getNome() {
        return nome;
    }

    public String getTipo() {
        return tipo;
    }

    public double getSalario() {
        return salario;
    }
}