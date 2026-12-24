package GUI;

import GUI.helpers.DrawingHelpers;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.util.Date;


public class WallClock {
    
    private int _radius;
    private Point _centerPoint;

    private Color _borderColor = Color.BLACK;
    private Color _hoursDashesColor = Color.BLACK;
    private Color _minutesDashesColor = Color.BLACK;
    private Color _hoursArmColor = Color.BLACK;
    private Color _minutesArmColor = Color.BLACK;
    private Color _secondsArmColor = Color.BLACK;

    public Color getBorderColor() {
        return _borderColor;
    }

    public void setBorderColor(Color _borderColor) {
        this._borderColor = _borderColor;
    }

    public Color getHoursDashesColor() {
        return _hoursDashesColor;
    }

    public void setHoursDashesColor(Color _hoursDashesColor) {
        this._hoursDashesColor = _hoursDashesColor;
    }

    public Color getMinutesDashesColor() {
        return _minutesDashesColor;
    }

    public void setMinutesDashesColor(Color _minutesDashesColor) {
        this._minutesDashesColor = _minutesDashesColor;
    }

    public Color getHoursArmColor() {
        return _hoursArmColor;
    }

    public void setHoursArmColor(Color _hoursArmColor) {
        this._hoursArmColor = _hoursArmColor;
    }

    public Color getMinutesArmColor() {
        return _minutesArmColor;
    }

    public void setMinutesArmColor(Color _minutesArmColor) {
        this._minutesArmColor = _minutesArmColor;
    }

    public Color getSecondsArmColor() {
        return _secondsArmColor;
    }

    public void setSecondsArmColor(Color _secondsArmColor) {
        this._secondsArmColor = _secondsArmColor;
    }
    
    public int getRadius() {
        return _radius;
    }

    public void setRadius(int _radius) {
        this._radius = _radius;
    }

    public int getBorderThickness() {
        return _radius * 5 / 200;
    }

    public Point getCenterPoint() {
        return _centerPoint;
    }

    public void setCenterPoint(Point _centerPoint) {
        this._centerPoint = _centerPoint;
    }

    public int getHoursArmThickness() {
        return _radius * 10 / 200;
    }

    public int getMinutesArmThickness() {
        return _radius * 8 / 200;
    }

    public int getSecondsArmThickness() {
        return _radius * 3 / 200;
    }

    public int getHoursDashesThickness() {
        return _radius * 5 / 200;
    }

    public int getMinutesDashesThickness() {
        return _radius * 2 / 200;
    }

    private int getHoursDashesLength(){
        
        return _radius / 8;
        
    }
    
    private int getMinutesDashesLength(){
        
        return _radius / 10;
        
    }
    
    private int getMinutesArmLength(){
        
        return _radius * 3 / 4;
        
    }
    
    private int getHoursArmLength(){
        
        return _radius * 2 / 4;
        
    }
    
    private int getSecondsArmLength(){
        
        return _radius * 3 / 4;
        
    }
    
    public WallClock(int _radius, Point _centerPoint) {
        this._radius = _radius;
        this._centerPoint = _centerPoint;
    }
    
    public void drawClock(Graphics2D g2, Date time){

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawClockBorder(g2);
        drawHoursDashes(g2);
        drawMinutesDashes(g2);
        drawHoursArm(g2, time.getHours() % 12, time.getMinutes());
        drawMinutesArm(g2, time.getMinutes(), time.getSeconds());
        drawSecondsArm(g2, time.getSeconds());
    }
    
    public void drawClock(Graphics2D g2, Date time, int radius, Point centerPoint){
        
        setRadius(radius);
        setCenterPoint(centerPoint);
        drawClock(g2, time);
        
    }
 
    private void drawClockBorder(Graphics2D g2){
        
        g2.setColor(getBorderColor());
        g2.setStroke(new BasicStroke(getBorderThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        DrawingHelpers.drawCircle(g2, getCenterPoint(), getRadius());
        
    }
 
    private void drawDashes(Graphics2D g2, int dashLength, int numberOfDashes){
        
        for (int i = 0; i < numberOfDashes; i++){
            
            Point temp = DrawingHelpers.getPointOf(getRadius(), 90 - (i * 360 / numberOfDashes));
            Point dashPoint = new Point(getCenterPoint().x + temp.x, getCenterPoint().y - temp.y);
             
            Point targetPoint = new Point(getCenterPoint().x - dashPoint.x, dashPoint.y - getCenterPoint().y);
            int angle = (int) Math.round(Math.toDegrees(Math.acos(Math.abs(targetPoint.x * 1.0) / getRadius())));
            
            if (targetPoint.x < 0)
            {
                if (targetPoint.y < 0)
                    angle = 180 + angle;
                else
                    angle = 180 - angle;
            }
            else
            {
                if (targetPoint.y < 0)
                    angle = -angle;
            }
            
            DrawingHelpers.drawLine(g2, dashLength, dashPoint, angle);
        }
        
    }
    
    private void drawHoursDashes(Graphics2D g2){
        
        g2.setColor(getHoursDashesColor());
        g2.setStroke(new BasicStroke(getHoursDashesThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        drawDashes(g2, getHoursDashesLength(), 12);
        
    }
    
    private void drawMinutesDashes(Graphics2D g2){
        
        g2.setColor(getMinutesDashesColor());
        g2.setStroke(new BasicStroke(getMinutesDashesThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        drawDashes(g2, getMinutesDashesLength(), 60);
    }
    
    private void drawHoursArm(Graphics2D g2, int hour, int minute){
        
        g2.setColor(getHoursArmColor());
        g2.setStroke(new BasicStroke(getHoursArmThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        
        int temp_angle = 90 - (hour * 360 / 12);
        double angle = temp_angle - (minute * ((360 / 12) * 1.0 / 60));
        
        DrawingHelpers.drawLine(g2, getHoursArmLength(), getCenterPoint(), angle);
    }
    
    private void drawMinutesArm(Graphics2D g2, int minute, int second){
        
        g2.setColor(getMinutesArmColor());
        g2.setStroke(new BasicStroke(getMinutesArmThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        
        int temp_angle = 90 - (minute * 360 / 60);
        double angle = temp_angle - (second * ((360 / 60) * 1.0 / 60));
        
        DrawingHelpers.drawLine(g2, getMinutesArmLength(), getCenterPoint(), angle);
    }

    private void drawSecondsArm(Graphics2D g2, int second){
        
        g2.setColor(getSecondsArmColor());
        g2.setStroke(new BasicStroke(getSecondsArmThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        DrawingHelpers.drawLine(g2, getSecondsArmLength(), getCenterPoint(), 90 - (second * 360 / 60));
    }
    
}
