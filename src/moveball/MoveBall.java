package moveball;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.Timer;

public class MoveBall extends JPanel {

    private int ballX;
    private int ballY;
    private int targetX;
    private int targetY;
    private final int radius = 12;
    private final int targetRadius = 5;
    private final int step = 4;
    private boolean hasClicked = false;
    private boolean moving = false;
    private Timer timer;

    public MoveBall() {
        setPreferredSize(new Dimension(600, 400));
        setBackground(Color.WHITE);

        timer = new Timer(20, e -> {
            if (!moving) {
                timer.stop();
                return;
            }

            int dx = targetX - ballX;
            int dy = targetY - ballY;

            if (Math.abs(dx) <= step) {
                ballX = targetX;
            } else {
                ballX += (dx > 0) ? step : -step;
            }

            if (Math.abs(dy) <= step) {
                ballY = targetY;
            } else {
                ballY += (dy > 0) ? step : -step;
            }

            if (ballX == targetX && ballY == targetY) {
                moving = false;
                timer.stop();
            }

            repaint();
        });

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                if (!hasClicked) {
                    ballX = getWidth() / 2;
                    ballY = getHeight() / 2;
                    hasClicked = true;
                }
                targetX = e.getX();
                targetY = e.getY();
                if (ballX != targetX || ballY != targetY) {
                    moving = true;
                    if (!timer.isRunning()) {
                        timer.start();
                    }
                    repaint();
                }
            }
        });
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        if (!hasClicked) {
            ballX = getWidth() / 2;
            ballY = getHeight() / 2;
        }

        if (moving) {
            g.setColor(Color.RED);
            g.fillOval(targetX - targetRadius, targetY - targetRadius, targetRadius * 2, targetRadius * 2);
        }

        g.setColor(Color.BLACK);
        g.fillOval(ballX - radius, ballY - radius, radius * 2, radius * 2);
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Move a Ball to the Clicked Point");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(new MoveBall());
        frame.pack();
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
