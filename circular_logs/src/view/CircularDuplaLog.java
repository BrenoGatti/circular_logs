package view;

import Controller.CircularDuplaController;

public class CircularDuplaLog {

    public static void main(String[] args) {
        
        String[] logsChegada = {
            "[01] Sistema Iniciado.", 
            "[02] Conexão Estabelecida.", 
            "[03] Processo 'A' ativo.", 
            "[04] Erro de Permissão.", 
            "[05] Processo 'B' falhou." 
        };
        
        String[] logsSobrescrita = {
            "[06] ALERTA: Iniciando Sobrescrita.",
            "[07] LOG MAIS RECENTE: Falha Crítica."
        };
        
        CircularDuplaController controller = new CircularDuplaController();
        
        controller.simularEntradaDeLogs(logsChegada);
        
        controller.simularEntradaDeLogs(logsSobrescrita);
        
        
        String ultimosLogs = controller.simularImpressaoDosUltimosLogs();
        System.out.println("\n--- Conteúdo Final do Buffer (Invertido) ---");
        System.out.println(ultimosLogs);

    }
}