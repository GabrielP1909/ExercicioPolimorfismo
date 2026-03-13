
package exerciciocontaenergia;

public class ContaEnergia {

    private String nomeCliente;
    private String numeroInstalacao;
    private double consumoKwh;
    private double valorConta;

    public ContaEnergia(String nomeCliente, String numeroInstalacao, double consumoKwh, double valorConta) {
        this.nomeCliente = nomeCliente;
        this.numeroInstalacao = numeroInstalacao;
        this.consumoKwh = consumoKwh;
        this.valorConta = valorConta;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public String getNumeroInstalacao() {
        return numeroInstalacao;
    }

    public double getConsumoKwh() {
        return consumoKwh;
    }

    public double getValorConta() {
        return valorConta;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public void setNumeroInstalacao(String numeroInstalacao) {
        this.numeroInstalacao = numeroInstalacao;
    }

    public void setConsumoKwh(double consumoKwh) {
        this.consumoKwh = consumoKwh;
    }

    public void setValorConta(double valorConta) {
        this.valorConta = valorConta;
    }
}
