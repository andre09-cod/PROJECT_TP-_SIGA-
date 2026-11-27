package siga; // Define que a classe pertence ao pacote siga.

import java.util.ArrayList; // Permite criar a lista interna de dados simulados.
import java.util.List; // Representa a lista de registros.

 // Esta classe representa o código inicial da atividade.
 // Ela simula um banco de dados para mostrar o problema que será refatorado.
public class BancoSimulado {

    // Cria uma lista estática para simular registros armazenados no banco.
    private static final List<String> LINHAS = new ArrayList<>();

    // Simula a execução de comandos de escrita, como INSERT, UPDATE e DELETE.
    public static void executar(String sql, String linha) {
        // Exibe no console o SQL que seria enviado ao banco.
        System.out.println("[SQL] " + sql);
        // Guarda a linha recebida na lista simulada.
        LINHAS.add(linha);
    }

    // Simula uma consulta ao banco de dados.
    public static List<String> consultar(String sql) {
        // Exibe no console o SQL que seria executado.
        System.out.println("[SQL] " + sql);
        // Retorna uma cópia da lista para não entregar a lista interna diretamente.
        return new ArrayList<>(LINHAS);
    }
}
