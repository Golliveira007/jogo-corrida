import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Carro {
    private int x, y;
    private int largura = 50, altura = 100;
    private BufferedImage imagem;

    public Carro(int x, int y) {
        this.x = x;
        this.y = y;

        try {
            imagem = ImageIO.read(new File("assets/carro.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void update(KeyHandler keyHandler) {
        if (keyHandler.esquerda) x -= 6;
        if (keyHandler.direita) x += 6;
        if (keyHandler.cima) y -= 6;
        if (keyHandler.baixo) y += 6;

        if (x < 0) x = 0;
        if (x + largura > GamePanel.WIDTH) x = GamePanel.WIDTH - largura;
        if (y < 0) y = 0;
        if (y + altura > GamePanel.HEIGHT) y = GamePanel.HEIGHT - altura;
    }

    public void desenhar(Graphics g) {
        if (imagem != null) {
            g.drawImage(imagem, x, y, largura, altura, null);
        }
    }

    public void resetPosition(int nx, int ny) {
        x = nx;
        y = ny;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }
}
