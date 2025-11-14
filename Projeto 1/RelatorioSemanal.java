public class RelatorioSemanal implements IRelatorio{
    private String fonteDados = "Dados agrupados por cidade";
    private String metrica = "Entregas semanais";
    private String formato = ".pbix";


    @Override
    public void preparar() {
       System.out.println("Relatório semanal sendo preparado. \nFonte de dados: " + this.fonteDados
       +". Metrica: " + this.metrica
       +". Formato: " + this.formato
        );
        criar();
    }

    private void criar() {
        System.out.println("Relatorio semanal criado com sucesso");
    }
}
