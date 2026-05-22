package SistemaAcademico.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Arc2D;
import java.awt.geom.GeneralPath;
import java.awt.geom.RoundRectangle2D;

import javax.swing.Icon;

public final class IconFactory {
    private IconFactory() {
    }

    public static Icon folder() {
        return new DrawIcon() {
            protected void draw(Graphics2D g) {
                g.setColor(new Color(230, 246, 255));
                g.fillRect(8, 12, 48, 40);
                g.setColor(new Color(87, 132, 160));
                g.setStroke(new BasicStroke(2f));
                g.drawRect(8, 12, 48, 40);
                g.setColor(new Color(84, 168, 196));
                g.fillRect(14, 9, 22, 9);
                g.setColor(new Color(106, 154, 86));
                g.fillPolygon(new int[] {13, 57, 49, 8}, new int[] {25, 18, 55, 55}, 4);
                g.setColor(new Color(235, 241, 232));
                g.fillOval(37, 30, 16, 16);
                g.setColor(Color.DARK_GRAY);
                g.drawOval(37, 30, 16, 16);
                g.fillOval(43, 35, 4, 4);
            }
        };
    }

    public static Icon save() {
        return new DrawIcon() {
            protected void draw(Graphics2D g) {
                g.setColor(new Color(22, 150, 129));
                g.fill(new RoundRectangle2D.Double(9, 14, 46, 38, 5, 5));
                g.setColor(new Color(5, 82, 72));
                g.fillRect(16, 10, 34, 8);
                g.setColor(Color.BLACK);
                g.setFont(new Font("Arial", Font.BOLD, 19));
                g.drawString("C", 25, 43);
            }
        };
    }

    public static Icon box() {
        return new DrawIcon() {
            protected void draw(Graphics2D g) {
                g.setColor(new Color(248, 248, 248));
                g.fillRect(12, 9, 39, 45);
                g.setColor(new Color(215, 215, 215));
                g.drawRect(12, 9, 39, 45);
                g.setColor(new Color(185, 154, 112));
                GeneralPath box = new GeneralPath();
                box.moveTo(27, 33);
                box.lineTo(43, 24);
                box.lineTo(53, 32);
                box.lineTo(36, 43);
                box.closePath();
                g.fill(box);
                g.setColor(new Color(110, 110, 110));
                g.setFont(new Font("Arial", Font.PLAIN, 9));
                g.drawString(".jar", 16, 50);
            }
        };
    }

    public static Icon javaIcon() {
        return new DrawIcon() {
            protected void draw(Graphics2D g) {
                g.setColor(new Color(248, 249, 250));
                g.fillRect(10, 8, 44, 48);
                g.setColor(new Color(220, 220, 220));
                g.drawRect(10, 8, 44, 48);
                g.setColor(new Color(238, 91, 12));
                g.setStroke(new BasicStroke(2f));
                g.draw(new Arc2D.Double(26, 9, 17, 31, 100, 150, Arc2D.OPEN));
                g.draw(new Arc2D.Double(23, 20, 24, 25, 110, 160, Arc2D.OPEN));
                g.setColor(new Color(52, 132, 178));
                g.drawArc(18, 37, 28, 8, 180, 220);
                g.drawArc(16, 43, 33, 8, 180, 220);
                g.drawLine(20, 53, 45, 53);
            }
        };
    }

    public static Icon power() {
        return new DrawIcon() {
            protected void draw(Graphics2D g) {
                g.setColor(new Color(211, 47, 47));
                g.fill(new RoundRectangle2D.Double(9, 10, 46, 46, 10, 10));
                g.setColor(Color.WHITE);
                g.setStroke(new BasicStroke(5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g.drawLine(32, 17, 32, 33);
                g.drawArc(20, 22, 24, 24, 135, 270);
            }
        };
    }

    private abstract static class DrawIcon implements Icon {
        public int getIconWidth() {
            return 64;
        }

        public int getIconHeight() {
            return 64;
        }

        public void paintIcon(Component c, Graphics graphics, int x, int y) {
            Graphics2D g = (Graphics2D) graphics.create();
            g.translate(x, y);
            g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            draw(g);
            g.dispose();
        }

        protected abstract void draw(Graphics2D g);
    }
}

