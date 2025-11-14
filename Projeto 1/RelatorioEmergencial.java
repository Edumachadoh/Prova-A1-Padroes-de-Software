public class RelatorioEmergencial implements IRelatorio{
    private String fonteDados = "Gráfico de barras horizontal";
    private String metrica = "Ocorencias das ultiams horas";
    private String formato = ".PPT";
 

    @Override
    public void preparar() {
       System.out.println("Relatório emergencial sendo preparado. \nFonte de dados: " + this.fonteDados
       +". Metrica: " + this.metrica
       +". Formato: " + this.formato
        );
        criar();
    }

    private void criar() {
        System.out.println("Relatorio emergencial criado com sucesso");
    }


}
