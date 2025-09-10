public class Calculadora {

    public static abstract class OperacaoMatematica {
        public abstract double calcular(double x, double y);
    }

    public static class Soma extends OperacaoMatematica {
        public double calcular(double x, double y) {
            return x + y;
        }
    }

    public static class Subtracao extends OperacaoMatematica {
        public double calcular(double x, double y) {
            return x - y;
        }
    }
        
    public static class Divisao extends OperacaoMatematica {
        public double calcular(double x, double y) {
            return x / y;
        }
    }
    
    public static class Multiplicacao extends OperacaoMatematica {
        public double calcular(double x, double y) {
            return x * y;
        }
    }

    public static void main(String[] args) {
        mostrarCalculo(new Soma(), 5, 5);
        mostrarCalculo(new Subtracao(), 10, 5);
        mostrarCalculo(new Divisao(), 10, 2);
        mostrarCalculo(new Multiplicacao(), 5, 5);
    }

    public static void mostrarCalculo(OperacaoMatematica operacao, double x, double y) {
        System.out.printf("O resultado é: %.2f%n", operacao.calcular(x, y));
    }
}
