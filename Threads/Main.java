public class Main {
    public static void main(String[] args) {
        System.out.println("--- Iniciando Simulação de Acesso ao Banco de Dados (Java) ---\n");

        DatabaseAccessThread[] threads = new DatabaseAccessThread[5];

        for (int i = 0; i < 5; i++) {
            threads[i] = new DatabaseAccessThread(i + 1);
        }

        for (int i = 0; i < 5; i++) {
            threads[i].start();
        }

        for (int i = 0; i < 5; i++) {
            try {
                threads[i].join();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }

        System.out.println("--- Todas as operações foram concluídas com sucesso. ---");
    }
}