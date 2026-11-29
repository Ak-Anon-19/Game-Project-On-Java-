package Game_Project;

import javax.swing.JPanel;
import javax.swing.ImageIcon;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Image;

public class GamePanel extends JPanel {

    private Image background;
    private IICT iict;

    private final int GAME_WIDTH = 1000;
    private final int GAME_HEIGHT = 560;

    public GamePanel() {
        ImageIcon icon = new ImageIcon("E:\\Java\\Game_Project\\Images\\ground.jpeg");
        background = icon.getImage();
        iict = new IICT();
    

        iict.setPosition(306, 14);
       
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(
                background,
                0,
                0,
                getWidth(),
                getHeight(),
                this);

        Graphics2D g2 = (Graphics2D) g.create();

        double scaleX = (double) getWidth() / GAME_WIDTH;
        double scaleY = (double) getHeight() / GAME_HEIGHT;

        g2.scale(scaleX, scaleY);

        iict.draw(g2, this);

        g2.dispose();
    }
}