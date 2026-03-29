
public class DatabaseConnectionManager {
    private static volatile DatabaseConnectionManager instanciaUnica;

    private DatabaseConnectionManager() {
        try {
            Thread.sleep(100); 
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println(">>> [SISTEMA] Nova (e ÚNICA) conexão com o banco de dados criada! <<<\n");
    }

    public static DatabaseConnectionManager getInstance() {
        if (instanciaUnica == null) {
            synchronized (DatabaseConnectionManager.class) {
                if (instanciaUnica == null) {
                    instanciaUnica = new DatabaseConnectionManager();
                }
            }
        }
        return instanciaUnica;
    }

    public void acessarBanco(String nomeThread, String query) {
        System.out.println("[" + nomeThread + "] Usando a instância: " + this.hashCode());
        System.out.println("[" + nomeThread + "] Executando: '" + query + "'...");
        
        try {
            long tempoProcessamento = (long) (Math.random() * 400 + 100);
            Thread.sleep(tempoProcessamento);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("[" + nomeThread + "] Consulta finalizada com sucesso.\n");
    }
}