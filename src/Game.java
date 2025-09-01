import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Game{
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame janela = new JFrame("Jogo de Corrida 2D");

            janela.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            janela.setResizable(false);

            GamePanel painel = new GamePanel();
            janela.add(painel);
            janela.pack();
            janela.setLocationRelativeTo(null);
            janela.setVisible(true);

            painel.requestFocusInWindow();
            painel.iniciarJogo();
        });
    }
}