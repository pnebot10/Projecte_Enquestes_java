package presentacio.vistes;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

/**
 * Component gràfic personalitzat que extén {@link JButton} per
 * representar un botó amb cantonades arrodonides i colors propis.
 * <p>
 * Aquest botó s’utilitza a la interfície gràfica per mantenir
 * una estètica consistent a tota l’aplicació.
 */
public class RoundJButton extends JButton {

    /** Radi de les cantonades arrodonides del botó. */
    private static final int ARC = 15;

    /** Mida preferida del botó. */
    protected Dimension preferredSize;

    /** Color principal del botó. */
    private static final Color COLOR_PRIMARIO = new Color(52, 152, 219);

    /** Color del botó quan el ratolí passa per sobre o està premut. */
    private static final Color COLOR_HOVER = new Color(41, 128, 185);

    /** Forma utilitzada per detectar si un punt està dins del botó. */
    private Shape shape;

    /**
     * Crea un nou botó amb cantonades arrodonides.
     *
     * @param text text que es mostrarà al botó
     * @param preferredSize mida preferida del botó
     */
    public RoundJButton(String text, Dimension preferredSize) {
        super(text);
        this.preferredSize = preferredSize;
        setBorderPainted(false);
        setContentAreaFilled(false);
        setFocusPainted(false);
        setForeground(Color.WHITE);
        setFont(getFont().deriveFont(Font.BOLD, 14f));
        setOpaque(false);
    }

    /**
     * Dibuixa el component amb un fons arrodonit i antialiasing.
     * <p>
     * El color del botó canvia quan el ratolí està a sobre
     * o quan el botó està premut.
     *
     * @param g context gràfic utilitzat per pintar el component
     */
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);

        Color backgroundColor = COLOR_PRIMARIO;
        if (getModel().isRollover() || getModel().isArmed()) {
            backgroundColor = COLOR_HOVER;
        }

        g2.setColor(backgroundColor);
        g2.fill(new RoundRectangle2D.Double(
                0, 0, getWidth(), getHeight(), ARC, ARC
        ));

        super.paintComponent(g);
        g2.dispose();
    }

    /**
     * Retorna la mida preferida del botó.
     *
     * @return dimensió preferida del component
     */
    @Override
    public Dimension getPreferredSize() {
        return preferredSize;
    }

    /**
     * Indica si un punt es troba dins de la forma arrodonida del botó.
     * <p>
     * Aquest mètode permet que la detecció de clics
     * respecti la forma arrodonida.
     *
     * @param x coordenada x del punt
     * @param y coordenada y del punt
     * @return {@code true} si el punt està dins del botó,
     *         {@code false} en cas contrari
     */
    @Override
    public boolean contains(int x, int y) {
        if (shape == null || !shape.getBounds().equals(getBounds())) {
            shape = new RoundRectangle2D.Float(
                    0, 0, getWidth(), getHeight(), ARC, ARC
            );
        }
        return shape.contains(x, y);
    }
}

