public class Gerente {
    public static void main(String[] args) {

         System.out.println("---------------------------");
        System.out.println("Gerente: Solicitando um relatório diário...");
        IFabrica fabricaDiaria = new FabricaRelatorioDiario( ); 
        
        IRelatorio relatorioDiario = fabricaDiaria.criar(); 
        
        relatorioDiario.preparar(); 

         System.out.println("---------------------------");
        System.out.println("Gerente: Solicitando um relatório semanal...");

        IFabrica fabricaSemanal = new FabricaRelatorioSemanal(); 
        
        IRelatorio relatorioSemanal = fabricaSemanal.criar(); 
        
        relatorioSemanal.preparar(); 

        System.out.println("---------------------------");
        System.out.println("Gerente: Solicitando um relatório emergencial...");

        IFabrica fabricaEmergencial = new FabricaRelatorioEmergencial(); 
        
        IRelatorio relatorioEmergencial = fabricaEmergencial.criar(); 
        
        relatorioEmergencial.preparar(); 
    }
}
