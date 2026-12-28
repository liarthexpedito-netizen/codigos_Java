package interfaci.interface_comparable;

public class Funcionario implements Comparable<Funcionario> {

    private String nome;
    private Double salario;

    public Funcionario() {}

    public Funcionario(String nome, Double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Double getSalario() {
        return salario;
    }

    public void setSalario(Double salario) {
        this.salario = salario;
    }

    //Comparable define a ordem natural da classe, o Java vai ordenar por 'salario' ou 'nome'?
    @Override
    public int compareTo(Funcionario outro) {
        return nome.compareTo(outro.getNome());
    }

}
