import java.awt.Graphics;
import java.awt.Color;

public class Estrada {
    private int y1, y2;
    private int velocidade = 5;

    public Estrada() {
        y1 = 0;
        y2 = -GamePanel.HEIGHT;
    }

    public void update() {
        y1 += velocidade;
        y2 += velocidade;

        if (y1 >= GamePanel.HEIGHT) y1 = -GamePanel.HEIGHT;
        if (y2 >= GamePanel.HEIGHT) y2 = -GamePanel.HEIGHT;
    }

    public void draw(Graphics g) {
        g.setColor(Color.GRAY);
        g.fillRect(0, y1, GamePanel.WIDTH, GamePanel.HEIGHT);
        g.fillRect(0, y2, GamePanel.WIDTH, GamePanel.HEIGHT);

        g.setColor(new Color(34,139,34));
        g.fillRect(0, y1, 60, GamePanel.HEIGHT);
        g.fillRect(GamePanel.WIDTH - 60, y1, 60, GamePanel.HEIGHT);
        g.fillRect(0, y2, 60, GamePanel.HEIGHT);
        g.fillRect(GamePanel.WIDTH - 60, y2, 60, GamePanel.HEIGHT);

        g.setColor(Color.WHITE);
        drawDashedLine(g, GamePanel.WIDTH / 2 - 10, y1);
        drawDashedLine(g, GamePanel.WIDTH / 2 - 10, y2);
    }

    private void drawDashedLine(Graphics g, int centerX, int offsetY) {
        int dashH = 40;
        int gap = 20;
        for (int y = offsetY; y < offsetY + GamePanel.HEIGHT; y += dashH + gap) {
            g.fillRect(centerX, y + 10, 20, dashH);
        }
    }
}
