public class AbordagemAgressiva implements ICalculo {

     @Override
    public void calcular(String formula, String peso, String criterio) {
        System.out.println("Abordagem agressiva executada! \nFormula: " + formula + " .Peso: " + peso + " .Criterio: " + criterio);
    }
}
