package GUI;

import GUI.helpers.ComponentFactory;
import GUI.helpers.GUIResources;
import GUI.helpers.GridBagConstraintsBuilder;
import core.helpers.SoundPlayer;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Desktop;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Image;
import java.awt.Insets;
import java.awt.Point;
import java.awt.event.ActionEvent;
import java.awt.event.ItemEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.net.URI;
import java.time.ZonedDateTime;
import java.util.Date;
import javax.swing.ImageIcon;
import javax.swing.JCheckBoxMenuItem;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPopupMenu;
import javax.swing.SwingUtilities;
import javax.swing.Timer;


public class JMainWindow extends JFrame{

    private void initialize_clockPopUpMenu(){
        
        // _clockTickSoundToggle
        _clockTickSoundToggle.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        _clockTickSoundToggle.setForeground(Color.BLACK);
        _clockTickSoundToggle.addItemListener(this::_clockTickSoundToggle_StateChanged);
        
        // fullScreenToggle
        JCheckBoxMenuItem fullScreenToggle = new JCheckBoxMenuItem("Full Screen", false);
        fullScreenToggle.setFont(new Font("Comic Sans MS", Font.BOLD, 20));
        fullScreenToggle.setForeground(Color.BLACK);
        fullScreenToggle.addItemListener(this::fullScreenToggle_StateChanged);
        
        _clockPopUpMenu.add(_clockTickSoundToggle);
        _clockPopUpMenu.addSeparator();
        _clockPopUpMenu.add(fullScreenToggle);
    }
    
    private void initializeFooter(){
        
        Dimension logoDimensions = new Dimension(20, 20);
        
        JLabel jLblMalekALtamimiLogoDisplay = new JLabel();
        jLblMalekALtamimiLogoDisplay.setPreferredSize(logoDimensions);
        jLblMalekALtamimiLogoDisplay.setHorizontalAlignment(JLabel.CENTER);
        jLblMalekALtamimiLogoDisplay.setIcon(new ImageIcon(GUIResources.malekAltamimiLogo.getScaledInstance(logoDimensions.width, logoDimensions.height, Image.SCALE_SMOOTH)));
        jLblMalekALtamimiLogoDisplay.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekALtamimiLogoDisplay.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekALtamimiLogoDisplay.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }

        });

        
        JLabel jLblMalekAltamimiPortfolioLink = ComponentFactory.CreateSimpleJLable("Altamimi.ly", Color.BLACK, JLabel.CENTER, new Font("Comic Sans MS", Font.BOLD, 15));
        jLblMalekAltamimiPortfolioLink.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        jLblMalekAltamimiPortfolioLink.setToolTipText("Click to visit Altamimi.ly");
        jLblMalekAltamimiPortfolioLink.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                malekAltamimiPorfolioLinkClicked(e);

            }
            
            @Override
            public void mouseExited(MouseEvent e) {

                malekAltamimiPorfolioLinkMouseExited(e);

            }

            @Override
            public void mouseEntered(MouseEvent e) {
                
                malekAltamimiPorfolioLinkMouseEntered(e);
            
            }
            
        });
        
        _jPnlFooter.setLayout(new GridBagLayout());
        _jPnlFooter.setOpaque(false);
        _jPnlFooter.add(jLblMalekAltamimiPortfolioLink, GridBagConstraintsBuilder.CreateConstraint(0, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
        _jPnlFooter.add(jLblMalekALtamimiLogoDisplay, GridBagConstraintsBuilder.CreateConstraint(1, 0, 0.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.NONE, new Insets(3, 3, 3, 3)));
    }
    
    private void initializeSoundPlayers(){
        
        try{
            
            _tickSoundPlayer = new SoundPlayer(GUIResources.tickSoundPath);
            
        }
        catch (Exception any)
        {
            JOptionPane.showMessageDialog(this, "Error loading sound files!", "Clock - sound error", JOptionPane.ERROR_MESSAGE);
        }
        
    }

    private void initializeClock(){
        
        _clock.setBorderColor(new Color(51, 70, 92));
        _clock.setHoursDashesColor(new Color(226, 232, 240));
        _clock.setMinutesDashesColor(new Color(100, 116, 139));
        _clock.setMinutesArmColor(new Color(248, 250, 252));
        _clock.setHoursArmColor(new Color(203, 213, 225));
        _clock.setSecondsArmColor(new Color(34, 211, 238));
        _clock.setCenterCircleColor(new Color(34, 211, 238));
        _clock.setBackGroundColor(new Color(17, 28, 46));
        
    }
    
    private void initializeComponents(){
        
        // this JFrame
        this.setTitle("Clock");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setIconImage(GUIResources.appIocn);
        this.setMinimumSize(new Dimension(300, 300));
        this.setLayout(new GridBagLayout());
        this.setLocationRelativeTo(null);

        // _clockPanel
        this.add(_clockPanel, GridBagConstraintsBuilder.CreateConstraint(0, 0, 1.0, 1.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH));
        
        // _clock
        initializeClock();
        
        // _clockPopUpMenu
        initialize_clockPopUpMenu();
        _clockPanel.setComponentPopupMenu(_clockPopUpMenu);
        
        // _jPnlFooter
        initializeFooter();
        this.add(_jPnlFooter, GridBagConstraintsBuilder.CreateConstraint(0, 1, 1.0, 0.0, GridBagConstraints.CENTER, GridBagConstraints.BOTH, new Insets(3, 10, 3, 10)));
    
    }
    
    public JMainWindow(){
    
        _clockPanel = new JPanel(){
            @Override
            protected void paintComponent(Graphics g) {

                super.paintComponent(g);
                paintClockPanel((Graphics2D) g);

            }
            
        };
        
        initializeComponents();
        initializeSoundPlayers();
        
        _refreshTimer.start();
    }

    private void paintClockPanel(Graphics2D g2){
        
        ZonedDateTime currentTime = ZonedDateTime.now();
        
        int clockRadius = ((_clockPanel.getWidth() < _clockPanel.getHeight() ? _clockPanel.getWidth() : _clockPanel.getHeight()) / 2) - 20;
        Point centerPoint = new Point(_clockPanel.getWidth() / 2, _clockPanel.getHeight() / 2);
        
        _clock.drawClock(g2, currentTime, clockRadius, centerPoint);
    }
    
    private void playTickSound(){
        
        if (_tickSoundPlayer == null) return;
        
        if (_tickSoundPlayer.isPlaying())
            _tickSoundPlayer.Stop();
        
        _tickSoundPlayer.rewindToStart();
        _tickSoundPlayer.Play();
        
    }
    
    private void refreshTimerAction(ActionEvent e){
        
        Date currentTime = new Date();
        
        if (_previousSecond != currentTime.getSeconds() && _clockTickSoundToggle.isSelected() && _previousSecond != -1)
            playTickSound();

        _previousSecond = (byte) currentTime.getSeconds();
        
        _clockPanel.repaint();
    }
    
    private void malekAltamimiPorfolioLinkClicked(MouseEvent e){
        
        if (SwingUtilities.isLeftMouseButton(e))
        {
            try{

                Desktop.getDesktop().browse(new URI(GUIResources.malekAltamimiPortfolioLink));

            }
            catch (Exception any)
            {
                // do nothing
            }
        }
            
    }
    
    private void malekAltamimiPorfolioLinkMouseEntered(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(new Color(50, 50, 50));
        
    }
    
    private void malekAltamimiPorfolioLinkMouseExited(MouseEvent e){
        
        JLabel linkLable = (JLabel) e.getSource();
        
        linkLable.setForeground(Color.BLACK);
        
    }

    private void _clockTickSoundToggle_StateChanged(ItemEvent e){
        
        if (_clockTickSoundToggle.isSelected())
        {
            _clockTickSoundToggle.setText("Sound On");
            _clockTickSoundToggle.setIcon(GUIResources.soundOnIcon);
        }
        else
        {
            _clockTickSoundToggle.setText("Sound Off");
            _clockTickSoundToggle.setIcon(GUIResources.soundOffIcon);
        }
        
    }
    
    private void fullScreenToggle_StateChanged(ItemEvent e){
        
        this.dispose();
        
        boolean isFullScreen = ((JCheckBoxMenuItem) e.getSource()).isSelected();
        
        if (isFullScreen)
        {
            _previousSize = this.getSize();
            _previousLocationOnScreen = this.getLocation();
            _previousExtendedState = this.getExtendedState();
            
            this.setUndecorated(true);
            this.setExtendedState(JFrame.MAXIMIZED_BOTH);
        }
        else
        {
            this.setUndecorated(false);
            this.setExtendedState(_previousExtendedState);
            this.setSize(_previousSize);
            this.setLocation(_previousLocationOnScreen);
        }
        
        this.setVisible(true);
    }
    
    private final JPanel _clockPanel;
    private final WallClock _clock = new WallClock(100, new Point(100, 100));
    private final Timer _refreshTimer = new Timer(100, this::refreshTimerAction);
    private final JPanel _jPnlFooter = new JPanel();
    private SoundPlayer _tickSoundPlayer;
    private final JPopupMenu _clockPopUpMenu = new JPopupMenu("Clock Menu");
    private final JCheckBoxMenuItem _clockTickSoundToggle = new JCheckBoxMenuItem("Sound On", GUIResources.soundOnIcon, true);

    // for full screen 
    private Dimension _previousSize = null;
    private Point _previousLocationOnScreen = null;
    private int _previousExtendedState;
    
    private byte _previousSecond = -1; 
}
