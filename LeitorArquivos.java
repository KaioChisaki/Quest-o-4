import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.LinkedList;

public class LeitorArquivos {
    private static final String NOME_ARQUIVO = "alunosOrdenados.txt";

    public static void main(String[] args) {
        LinkedList<Aluno> listaAluno = new LinkedList<>();
        Aluno a,b;

        try (BufferedReader reader = new BufferedReader(new FileReader(NOME_ARQUIVO))) {
            int numRegistros = Integer.parseInt(reader.readLine().trim());
            System.out.println("Número de registros: " + numRegistros);
            long inicio = System.nanoTime();
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] partes = linha.split(";");
                int id = Integer.parseInt(partes[0]);
                String nome = partes[1];
                float nota = Float.parseFloat(partes[2]);
                a = new Aluno(id,nome);
                int meio = listaAluno.size()/2;
                listaAluno.add(meio,a);

                //System.out.printf("ID: %d | Nome: %s | Nota: %.2f%n", id, nome, nota);
            }

            //b = listaAluno.getLast();
            //b = listaAluno.get((listaAluno.size())-2);
            //b = listaAluno.get(listaAluno.size()/2);
            long fim = System.nanoTime();
            long duracao = fim - inicio;
            System.out.println(duracao);
            //System.out.println(b);
            //System.out.println(listaAluno);
        } catch (IOException e) {
            System.err.println("Erro ao ler o arquivo: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("Erro ao processar um dos valores numéricos: " + e.getMessage());
        }
    }
}