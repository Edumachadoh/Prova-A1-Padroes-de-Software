public class RelatorioDiario implements IRelatorio {
     private String fonteDados = "KPIs";
    private String metrica = "Distancia diaria percorrida";
    private String formato = ".PDF";


    @Override
    public void preparar() {
       System.out.println("Relatório diario sendo preparado. \nFonte de dados: " + this.fonteDados
       +". Metrica: " + this.metrica
       +". Formato: " + this.formato
        );

        criar();
    }

    private void criar() {
        System.out.println("Relatorio diario criado com sucesso");
    }
}
