package Controller;

import model.estrutura.CircularDupla;

public class CircularDuplaController {

    private CircularDupla<String> logs;

    public CircularDuplaController() {
        this.logs = new CircularDupla<>();
    }

    public void simularEntradaDeLogs(String[] novosLogs) {
        System.out.println("--- Adicionando LOGs ---");
        try {
            for (String log : novosLogs) {
                logs.append(log);
                System.out.println("ADICIONADO: " + log);
            }
        } catch (RuntimeException e) {
            System.err.println("ERRO: " + e.getMessage());
        }
    }

    public String simularImpressaoDosUltimosLogs() {
        System.out.println("\n--- IMPRESSÃO INVERTIDA (Últimos Logs) ---");
        String resultado = logs.imprimirLogsInvertidos();
        System.out.println("IMPRESSÃO CONCLUÍDA.");
        return resultado;
    }
}