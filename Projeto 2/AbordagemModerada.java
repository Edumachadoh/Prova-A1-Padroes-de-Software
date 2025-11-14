public class AbordagemModerada implements ICalculo{

    @Override
    public void calcular(String formula, String peso, String criterio) {
        System.out.println("Abordagem moderada sendo realizada!\nFormula: " + formula + " .Peso: " + peso + " .Criterio: " + criterio);
    }
    
    
}
