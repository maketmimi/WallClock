package GUI.helpers;

import java.awt.Image;
import java.awt.Toolkit;
import javax.swing.ImageIcon;


public final class GUIResources {

    public static final Image appIocn = Toolkit.getDefaultToolkit().createImage("assets/images/appicon.png");
    public static final Image malekAltamimiLogo = Toolkit.getDefaultToolkit().createImage("assets/images/malekaltamimilogo.png");
    public static final ImageIcon soundOnIcon = new ImageIcon(Toolkit.getDefaultToolkit().createImage("assets/images/soundon.png").getScaledInstance(32, 32, Image.SCALE_SMOOTH));
    public static final ImageIcon soundOffIcon = new ImageIcon(Toolkit.getDefaultToolkit().createImage("assets/images/soundoff.png").getScaledInstance(32, 32, Image.SCALE_SMOOTH));
    public static final String malekAltamimiPortfolioLink = "https://altamimi.ly";
    public static final String tickSoundPath = "assets/sounds/tick3.wav";
    
}
