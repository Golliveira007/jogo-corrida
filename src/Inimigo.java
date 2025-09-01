import java.awt.Graphics;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;
import java.io.IOException;

public class Inimigo {
    private int x, y;
    private int largura = 50, altura = 100;
    private int velocidade;
    private BufferedImage imagem;

    public Inimigo(int x, int y, int velocidade) {
        this.x = x;
        this.y = y;
        this.velocidade = velocidade;

        try {
            imagem = ImageIO.read(new File("assets/inimigo.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void atualizar() {
        y += velocidade;
    }

    public void desenhar(Graphics g) {
        if (imagem != null) {
            g.drawImage(imagem, x, y, largura, altura, null);
        }
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getLargura() { return largura; }
    public int getAltura() { return altura; }
}
