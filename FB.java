import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class FB extends JPanel implements ActionListener, KeyListener {
    int birdY = 250, velocity = 0, score = 0;
    boolean gameOver = false;
    ArrayList<Rectangle> pipes = new ArrayList<>();
    Timer timer = new Timer(20, this);
    Random rand = new Random();

    public FB() {
        JFrame frame = new JFrame("My Java Game");
        frame.setSize(400, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);
        frame.add(this);
        frame.addKeyListener(this);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        addPipe();
        addPipe();
        timer.start();
    }

    void addPipe() {
        int gap = 150;
        int height = 50 + rand.nextInt(250);
        int startX = pipes.isEmpty() ? 450 : pipes.get(pipes.size() - 1).x + 250;
        pipes.add(new Rectangle(startX, 0, 60, height));
        pipes.add(new Rectangle(startX, height + gap, 60, 600 - height - gap));
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.setColor(new Color(135, 206, 235));
        g.fillRect(0, 0, 400, 600);

        g.setColor(Color.YELLOW);
        g.fillOval(80, birdY, 30, 30);

        g.setColor(new Color(34, 139, 34));
        for (Rectangle pipe : pipes) {
            g.fillRect(pipe.x, pipe.y, pipe.width, pipe.height);
        }

        g.setColor(Color.WHITE);
        g.setFont(new Font("Arial", Font.BOLD, 28));
        g.drawString("Score: " + score, 20, 40);

        if (gameOver) {
            g.setColor(Color.RED);
            g.drawString("GAME OVER!", 110, 280);
            g.setFont(new Font("Arial", Font.PLAIN, 18));
            g.drawString("Press SPACE to restart", 105, 315);
        }
    }

    public void actionPerformed(ActionEvent e) {
        if (!gameOver) {
            velocity += 1;
            birdY += velocity;

            for (int i = 0; i < pipes.size(); i++) {
                Rectangle pipe = pipes.get(i);
                pipe.x -= 4;
                if (pipe.intersects(new Rectangle(80, birdY, 30, 30))) {
                    gameOver = true;
                }
                if (pipe.y == 0 && pipe.x + pipe.width == 80) {
                    score++;
                }
            }

            if (pipes.get(0).x + 60 < 0) {
                pipes.remove(0);
                pipes.remove(0);
                addPipe();
            }

            if (birdY > 540 || birdY < 0) {
                gameOver = true;
            }
        }
        repaint();
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            if (gameOver) {
                birdY = 250;
                velocity = 0;
                score = 0;
                pipes.clear();
                addPipe();
                addPipe();
                gameOver = false;
            } else {
                velocity = -11;
            }
        }
    }

    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}

    public static void main(String[] args) {
        new FB();
    }
}
