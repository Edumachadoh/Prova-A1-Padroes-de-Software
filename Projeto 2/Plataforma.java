public class Plataforma {
    public static void main(String[] args) {
        CalculoContexto calculadora = new CalculoContexto(new AbordagemAgressiva());
        calculadora.executar("Investimento x Mediana / Inflacao", "10", "Alta de 10% na acao");

        System.out.println("-------------------------");
        calculadora.setAbordagem(new AbordagemConservadora());
        calculadora.executar("Custo + Ebtda", "2", "Reducao na quantidade de mercado");

          System.out.println("-------------------------");
        calculadora.setAbordagem(new AbordagemModerada());
        calculadora.executar("Ascencao / Media", "20", "Alta na Nasdac");

    }
    
}
