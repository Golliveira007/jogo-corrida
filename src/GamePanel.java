import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Font;
import java.awt.Color;
import java.awt.Rectangle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class GamePanel extends JPanel implements Runnable {
    public static final int WIDTH = 800;
    public static final int HEIGHT = 600;

    private Thread thread;
    private boolean running;
    private final int FPS = 60;

    private Carro carro;
    private Estrada estrada;
    private ArrayList<Inimigo> inimigos;
    private Random random;
    private KeyHandler keyHandler;

    private int score;
    private boolean gameOver;
    private int spawnTimer;

    public GamePanel() {
        this.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        this.setBackground(Color.DARK_GRAY);
        this.setFocusable(true);

        keyHandler = new KeyHandler();
        this.addKeyListener(keyHandler);

        inicializar();
    }

    private void inicializar() {
        carro = new Carro(WIDTH / 2 - 25, HEIGHT - 120);
        estrada = new Estrada();
        inimigos = new ArrayList<>();
        random = new Random();
        score = 0;
        gameOver = false;
        spawnTimer = 0;
    }

    public void iniciarJogo() {
        running = true;
        thread = new Thread(this);
        thread.start();
    }

    @Override
    public void run() {
        double intervalo = 1000000000.0 / FPS;
        double delta = 0;
        long ultimoTempo = System.nanoTime();
        long timer = 0;

        while (running) {
            long agora = System.nanoTime();
            delta += (agora - ultimoTempo) / intervalo;
            timer += (agora - ultimoTempo);
            ultimoTempo = agora;

            if (delta >= 1) {
                update();
                repaint();
                delta--;
            }

            if (timer >= 1000000000L) {
                if (!gameOver) score += 1;
                timer = 0;
            }
        }
    }

    private void update() {
        if (!gameOver) {
            estrada.update();
            carro.update(keyHandler);

            spawnTimer++;
            int spawnInterval = Math.max(30, 120 - score / 5);
            if (spawnTimer >= spawnInterval) {
                int laneX = random.nextInt(WIDTH - 50);
                int velocidade = 2 + random.nextInt(4);
                inimigos.add(new Inimigo(laneX, -100, velocidade));
                spawnTimer = 0;
            }

            Iterator<Inimigo> it = inimigos.iterator();
            while (it.hasNext()) {
                Inimigo i = it.next();
                i.atualizar();
                if (i.getY() > HEIGHT) {
                    it.remove();
                } else {
                    Rectangle r1 = new Rectangle(carro.getX(), carro.getY(), carro.getLargura(), carro.getAltura());
                    Rectangle r2 = new Rectangle(i.getX(), i.getY(), i.getLargura(), i.getAltura());
                    if (r1.intersects(r2)) {
                        gameOver = true;
                        break;
                    }
                }
            }
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        estrada.draw(g);

        for (Inimigo i : inimigos) {
            i.desenhar(g);
        }

        carro.desenhar(g);

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 18));
        g.drawString("Score: " + score, 10, 20);

        if (gameOver) {
            g.setColor(new Color(0, 0, 0, 170));
            g.fillRect(0, HEIGHT / 2 - 80, WIDTH, 160);

            g.setColor(Color.RED);
            g.setFont(new Font("Arial", Font.BOLD, 48));
            String msg = "GAME OVER";
            int sw = g.getFontMetrics().stringWidth(msg);
            g.drawString(msg, WIDTH / 2 - sw / 2, HEIGHT / 2 - 10);

            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.PLAIN, 20));
            String msg2 = "Pressione R para reiniciar";
            int sw2 = g.getFontMetrics().stringWidth(msg2);
            g.drawString(msg2, WIDTH / 2 - sw2 / 2, HEIGHT / 2 + 30);

            if (keyHandler.reiniciar) {
                reiniciar();
                keyHandler.reiniciar = false;
            }
        }
    }

    private void reiniciar() {
        inimigos.clear();
        score = 0;
        gameOver = false;
        carro.resetPosition(WIDTH / 2 - 25, HEIGHT - 120);
    }
}
