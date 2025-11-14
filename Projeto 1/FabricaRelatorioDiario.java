public class FabricaRelatorioDiario implements IFabrica{

    @Override
    public IRelatorio criar() {
        return new RelatorioDiario();
    }
    
}
