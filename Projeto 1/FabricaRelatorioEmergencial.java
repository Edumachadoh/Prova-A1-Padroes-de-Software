public class FabricaRelatorioEmergencial implements IFabrica{

    @Override
    public IRelatorio criar() {
        return new RelatorioEmergencial();
    }
    
}
