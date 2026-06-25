package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Umasa");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new CanvasPanel());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });

    }
}

class CanvasPanel extends JPanel {
    CanvasPanel() {
        setPreferredSize(new Dimension(800, 600));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g;

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g.setColor(new Color(30, 30, 40));
        g.fillRect(0, 0, getWidth(), getHeight());

        int w = getWidth();
        int h = getHeight();

        Path2D triangle = new Path2D.Double();
        triangle.moveTo(w / 2.0, h * 0.2);
        triangle.lineTo(w * 0.8, h * 0.8);
        triangle.lineTo(w * 0.2, h * 0.8);
        triangle.closePath();

        g2.setColor(Color.RED);
        g2.fill(triangle);

    }
}