public class Conta {
    // Atributos 
    private String nome; 
    private int agencia; 
    private long numConta; 
    private double saldo; 
    
    // Métodos 
    // GET E SET - NOME
    public String getNome() {
        return nome;
    }
    
    public void setNome(String nome) {
        this.nome = nome; 
    }
    
    // GET E SET - AGÊNCIA
    public int getAgencia() {
        return agencia;
    }
    
    public void setAgencia(int agencia) {
        this.agencia = agencia;
    }
    
    // GET E SET - NUM DA CONTA
    public long getNumConta() {
        return numConta;
    }
    
    public void setNumConta(long numConta) {
        this.numConta = numConta;
    }
    
    // GET E SET - SALDO 
    public double getSaldo() {
        return saldo;
    }
    
    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }
    
    public static void main(String args[]) {
        Conta cliente1 = new Conta();
        
        cliente1.setNome("Jonas");
        cliente1.setAgencia(5678);
        cliente1.setNumConta(00012345);
        cliente1.setSaldo(45000);
        
        System.out.println(cliente1.getNome());
        System.out.println(cliente1.getAgencia());
        System.out.println(cliente1.getNumConta());
        System.out.println(cliente1.getSaldo());
    
    }
    
}