public class CalculoContexto {
    private ICalculo abordagem;

    CalculoContexto (ICalculo abordagem) {
        this.abordagem = abordagem;
    }

    public void setAbordagem(ICalculo abordagem) {
        this.abordagem = abordagem;
    }

    public void executar(String formula, String peso, String criterio) {
        this.abordagem.calcular(formula, peso, criterio);
    }

}