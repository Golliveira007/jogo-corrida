import java.awt.event.KeyListener;
import java.awt.event.KeyEvent;

public class KeyHandler implements KeyListener {
    public boolean cima, baixo, esquerda, direita;
    public boolean reiniciar;

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_UP) cima = true;
        if (code == KeyEvent.VK_DOWN) baixo = true;
        if (code == KeyEvent.VK_LEFT) esquerda = true;
        if (code == KeyEvent.VK_RIGHT) direita = true;
        if (code == KeyEvent.VK_R) reiniciar = true;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (code == KeyEvent.VK_UP) cima = false;
        if (code == KeyEvent.VK_DOWN) baixo = false;
        if (code == KeyEvent.VK_LEFT) esquerda = false;
        if (code == KeyEvent.VK_RIGHT) direita = false;
        if (code == KeyEvent.VK_R) reiniciar = false;
    }

    @Override
    public void keyTyped(KeyEvent e) {}
}
