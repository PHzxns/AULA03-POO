public  class Professor extends Pessoa {

    private int cargaHoraria;
    private double Salario;

    public Professor(String nome, int idade, int cargaHoraria, double Salario) {
        setNome(nome);
        setIdade(idade);
        this.cargaHoraria = cargaHoraria;
        this.Salario = Salario;

    }

    public void recebeSalario() {
        System.out.println(getNome() + "Recebe o salario de " + this.Salario);
    }

    public int getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(int cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

}
