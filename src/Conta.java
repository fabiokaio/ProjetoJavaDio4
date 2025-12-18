public class Conta implements InterfaceConta{
    //Atributos
    private String numeroDaConta;
    private  double saldo;
    private String dono;
    
    public Conta(String numeroDaConta, double saldo, String dono){
        this.numeroDaConta = numeroDaConta;
        this.saldo = saldo;
        this.dono = dono;
    }

    public String getNumeroDaConta() {
        return numeroDaConta;
    }
    public double getSaldo() {
        return saldo;
    }public String getDono() {
        return dono;
    }
    //Métodos
    public void sacar(double valor){
        if (valor < 0) {
            System.out.println("Não é permitido saque de valor negativo.");
            return;
        }
        
        if(valor > this.saldo){
            System.out.println("Saldo insulficiente ! ");
        }else{
            System.out.println("Saldo Atual : " +this.saldo);
            this.saldo -= valor;
            System.out.println("Saldo atual : " +this.saldo);
            System.out.println("Valor sacado com sucesso.");
        }
    }
    public void depositar(double valor){
        System.out.println("Seu saldo : " +this.saldo);
        if(valor > 0){
            this.saldo += valor;
        }else {
            System.out.println("Depósito não permitido.");
        }
    }
    
    public void transferir(double valor, InterfaceConta contaDestino) {
    if (valor <= 0) {
        System.out.println("Valor de transferência deve ser positivo.");
        return;
    }

    // Tentamos sacar da conta atual (this)
    if (valor <= this.saldo) {
        this.sacar(valor);           // Reutiliza a lógica de saque 
        contaDestino.depositar(valor); // Reutiliza a lógica de depósito da outra conta
        System.out.println("Transferência concluída com sucesso!");
    } else {
        System.out.println("Transferência não realizada: Saldo insuficiente.");
    }
}

    public void imprimirExtrato(){
        System.out.println("Seu extrato : ");
    }

}
