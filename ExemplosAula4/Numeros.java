import java.util.Scanner; 

public class Numeros {
    private int numero1; 
    private int numero2; 
    
    public int getNumero1() {
        return numero1;
        }
    
    public void setNumero1(int numero1){
        this.numero1 = numero1;
        }
    
    public int getNumero2() {
        return numero2;
        }
    
    public void setNumero2(int numero2) {
        this.numero2 = numero2;
        }
    
    public void Soma(int a, int b) {
        System.out.printf("A soma é: %d", a + b);
        }
        

    
    public static void main(String args[]) {
        Scanner ler = new Scanner(System.in);
        Numeros n = new Numeros();
        
        System.out.printf("Informe o 1ª numero: ");
        n.setNumero1(ler.nextInt());
        
        System.out.printf("\nInforme o 2ª numero: ");
        n.setNumero2(ler.nextInt());
        
        n.Soma(n.getNumero1(), n.getNumero2());
        
        
    }
}
