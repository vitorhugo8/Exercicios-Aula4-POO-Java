public class Encapsula1 {
    public static class Numeros {
        private int numero; 
        // Número é um atributo privado da classe Numeros, ou seja, só pode ser acessado aqui
        
        public void setNumero(int novoNumero) {
            numero = novoNumero;
            // Método set para inserir o valor no atributo privado
        }
        
        public int getNumero() {
            return numero;
            // Método get para obter o valor no atributo privado numero
        }
        
    }
    
    public static void main(String args[]) {
        Numeros n = new Numeros();
        n.setNumero(15);
        System.out.println(n.getNumero());
    }
}