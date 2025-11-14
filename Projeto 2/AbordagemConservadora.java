public class AbordagemConservadora implements ICalculo{
    @Override
    public void calcular(String formula, String peso, String criterio) {
        System.out.println("Abordagem conservadora em progresso!\nFormula: " + formula + " .Peso: " + peso + " .Criterio: " + criterio);
    }
}
