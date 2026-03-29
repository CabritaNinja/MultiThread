public class DatabaseAccessThread extends Thread {
    private int idThread;

    public DatabaseAccessThread(int idThread) {
        this.idThread = idThread;
        this.setName("Thread-" + idThread);
    }

    @Override
    public void run() {
        System.out.println("[" + this.getName() + "] Iniciando e solicitando conexão...");
        
        DatabaseConnectionManager gerenciador = DatabaseConnectionManager.getInstance();
        
        gerenciador.acessarBanco(this.getName(), "SELECT * FROM clientes WHERE id = " + idThread);
    }
}