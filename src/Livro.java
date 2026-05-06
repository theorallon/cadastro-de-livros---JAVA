public class Livro {
    private String titulo, autor, genero;
    private int ano;
    private boolean isEmprestado;

    public Livro(int ano, String autor, String genero, String titulo) {
        this.ano = ano;
        this.autor = autor;
        this.genero = genero;
        this.titulo = titulo;
        this.isEmprestado = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public boolean isEmprestado() {
        return isEmprestado;
    }

    public void emprestar() {
        isEmprestado = true;
    }

    public void devolver() {
        isEmprestado = false;
    }

    @Override
    public String toString() {
        String status = isEmprestado ? "Emprestado" : "Disponível";
        return "Título: " + titulo +
               " | Ano: " + ano +
               " | Autor: " + autor +
               " | Gênero: " + genero +
               " | Status: " + status;
    }
}