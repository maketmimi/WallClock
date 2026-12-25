package GUI.helpers;

import java.awt.Graphics2D;
import java.awt.Point;


public final class DrawingHelpers {

    public static void drawLine(Graphics2D g2, int length, Point startPoint, double angle){
        
        int to_x = (int) Math.round(((length * Math.cos(Math.toRadians(angle))) + startPoint.x));
        int to_y = (int) Math.round((-(length * Math.sin(Math.toRadians(angle))) + startPoint.y));
        
        g2.drawLine(startPoint.x, startPoint.y, to_x, to_y);
    }
    
    public static void drawCircle(Graphics2D g2, Point center, int radius){
        
        g2.drawOval(center.x - radius, center.y - radius, 2 * radius, 2 * radius);
        
    }
    
    public static void fillCircle(Graphics2D g2, Point center, int radius){
        
        g2.fillOval(center.x - radius, center.y - radius, 2 * radius, 2 * radius);
        
    }
 
    public static Point getPointOf(int r, int angle){
        
        int x = (int) Math.round(r * Math.cos(Math.toRadians(angle)));
        int y = (int) Math.round(r * Math.sin(Math.toRadians(angle)));
        
        return new Point(x, y);
    }
    
}
