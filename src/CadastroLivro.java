import java.awt.FlowLayout;
import java.util.ArrayList;
import javax.swing.*;

public class CadastroLivro extends JFrame {

    private JTextField campoTitulo;
    private JTextField campoAno;
    private JTextField campoAutor;
    private JTextField campoGenero;

    private JButton botaoCadastrar;
    private JButton botaoEmprestar;
    private JButton botaoDevolver;

    private JTextArea areaTexto;

    private ArrayList<Livro> lista = new ArrayList<>();

    public CadastroLivro() {
        setTitle("Cadastro de Livros");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        campoTitulo = new JTextField(15);
        campoAno = new JTextField(4);
        campoAutor = new JTextField(15);
        campoGenero = new JTextField(15);

        botaoCadastrar = new JButton("Cadastrar");
        botaoEmprestar = new JButton("Emprestar");
        botaoDevolver = new JButton("Devolver");

        areaTexto = new JTextArea(15, 40);
        areaTexto.setEditable(false);

        // Ações
        botaoCadastrar.addActionListener(e -> cadastrarLivro());
        botaoEmprestar.addActionListener(e -> emprestarLivro());
        botaoDevolver.addActionListener(e -> devolverLivro());

        // Layout
        add(new JLabel("Título: "));
        add(campoTitulo);

        add(new JLabel("Ano: "));
        add(campoAno);

        add(new JLabel("Autor: "));
        add(campoAutor);

        add(new JLabel("Gênero: "));
        add(campoGenero);

        add(botaoCadastrar);
        add(botaoEmprestar);
        add(botaoDevolver);

        add(new JScrollPane(areaTexto));
    }

    private void cadastrarLivro() {
        String titulo = campoTitulo.getText().trim();
        String anoTexto = campoAno.getText().trim();
        String autor = campoAutor.getText().trim();
        String genero = campoGenero.getText().trim();

        if (titulo.isEmpty() || anoTexto.isEmpty() || autor.isEmpty() || genero.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Preencha todos os campos!");
            return;
        }

        int ano;
        try {
            ano = Integer.parseInt(anoTexto);
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Ano inválido!");
            return;
        }

        if (ano < 1000 || ano > 2026) {
            JOptionPane.showMessageDialog(this, "Informe um ano válido!");
            return;
        }

        Livro livro = new Livro(ano, autor, genero, titulo);
        lista.add(livro);

        atualizarLista();
        limparCampos();
    }

    private void emprestarLivro() {
        String titulo = JOptionPane.showInputDialog(this, "Digite o título do livro:");

        if (titulo == null || titulo.trim().isEmpty()) return;

        for (Livro l : lista) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                if (l.isEmprestado()) {
                    JOptionPane.showMessageDialog(this, "Livro já está emprestado!");
                } else {
                    l.emprestar();
                    JOptionPane.showMessageDialog(this, "Livro emprestado com sucesso!");
                }
                atualizarLista();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Livro não encontrado!");
    }

    private void devolverLivro() {
        String titulo = JOptionPane.showInputDialog(this, "Digite o título do livro:");

        if (titulo == null || titulo.trim().isEmpty()) return;

        for (Livro l : lista) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                if (!l.isEmprestado()) {
                    JOptionPane.showMessageDialog(this, "Livro já está disponível!");
                } else {
                    l.devolver();
                    JOptionPane.showMessageDialog(this, "Livro devolvido com sucesso!");
                }
                atualizarLista();
                return;
            }
        }

        JOptionPane.showMessageDialog(this, "Livro não encontrado!");
    }

    private void atualizarLista() {
        areaTexto.setText("");
        for (Livro l : lista) {
            areaTexto.append(l.toString() + "\n");
        }
    }

    private void limparCampos() {
        campoTitulo.setText("");
        campoAno.setText("");
        campoAutor.setText("");
        campoGenero.setText("");
    }

    public static void main(String[] args) {
        new CadastroLivro().setVisible(true);
    }
}