package presentacio.vistes;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Componente JButton personalizado para tener esquinas redondeadas
 * y colores de fondo definidos.
 */
public class RoundJButtonRed extends JButton {

    // El radio de las esquinas redondeadas
    private static final int ARC = 15;
    protected Dimension preferredSize;

    // Colores base de la aplicación
    private static final Color COLOR_PRIMARIO = new Color(200, 0, 0); // Azul brillante
    private static final Color COLOR_HOVER = new Color(150, 0, 0); // Azul más oscuro

    public RoundJButtonRed(String text, Dimension preferredSize) {
        super(text);
        this.preferredSize = preferredSize;

        setContentAreaFilled(false); // No usar el fondo por defecto
        setFocusPainted(false);      // No pintar el borde de foco
        setForeground(Color.WHITE);  // Texto en blanco para contraste
        setFont(getFont().deriveFont(Font.BOLD, 14f)); // Fuente negrita
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        // Habilitar anti-aliasing para bordes suaves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Seleccionar el color: hover si el ratón está encima o está presionado
        Color backgroundColor = COLOR_PRIMARIO;
        if (getModel().isRollover() || getModel().isArmed()) {
            backgroundColor = COLOR_HOVER;
        }

        g2.setColor(backgroundColor);

        // Dibujar el rectángulo redondeado
        g2.fill(new RoundRectangle2D.Double(
                0, 0, getWidth(), getHeight(), ARC, ARC
        ));

        // Pintar el texto y el ícono
        super.paintComponent(g);
        g2.dispose();
    }

    // No dibujar el borde por defecto de Swing
    @Override
    protected void paintBorder(Graphics g) {
        // Dejar vacío para no pintar el borde cuadrado
    }

    @Override
    public Dimension getPreferredSize() {
        // Asegurar un tamaño adecuado, puedes ajustar esto si es necesario.
        return preferredSize;
    }

    private Shape shape;
    @Override
    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), ARC, ARC);
        }
        return shape.contains(x, y);
    }
}
