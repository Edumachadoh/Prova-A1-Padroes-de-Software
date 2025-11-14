public class FabricaRelatorioSemanal implements IFabrica {

    @Override
    public IRelatorio criar() {
        return new RelatorioSemanal();
    }
    
}
