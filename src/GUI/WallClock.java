package GUI;

import GUI.helpers.DrawingHelpers;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.time.ZonedDateTime;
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
    private Color _centerCircleColor = Color.BLACK;
    private Color _backGroundColor = new Color(0, 0, 0, 0);

    public Color getBackGroundColor() {
        return _backGroundColor;
    }

    public void setBackGroundColor(Color _backGroundColor) {
        this._backGroundColor = _backGroundColor;
    }

    public Color getCenterCircleColor() {
        return _centerCircleColor;
    }

    public void setCenterCircleColor(Color _centerCircleColor) {
        this._centerCircleColor = _centerCircleColor;
    }
    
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
    
    private int getClockCenterCircleRadius(){
        
        return _radius / 25;
        
    }
    
    public WallClock(int _radius, Point _centerPoint) {
        this._radius = _radius;
        this._centerPoint = _centerPoint;
    }
    
    public void drawClock(Graphics2D g2, ZonedDateTime time){

        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        drawClockBackground(g2);
        drawMinutesDashes(g2);
        drawHoursDashes(g2);
        drawClockBorder(g2);
        drawHoursArm(g2, time.getHour() % 12, time.getMinute());
        drawMinutesArm(g2, time.getMinute(), time.getSecond());
        drawSecondsArm(g2, time.getSecond());
        drawClockCenter(g2);
    }
    
    public void drawClock(Graphics2D g2, ZonedDateTime time, int radius, Point centerPoint){
        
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
        
        int angleBetweenDashes = 360 / numberOfDashes;
        int dashLineAngle = -90;
        
        for (int i = 0; i < numberOfDashes; i++){
            
            Point temp = DrawingHelpers.getPointOf(getRadius(), 90 - (i * angleBetweenDashes));
            Point dashPoint = new Point(getCenterPoint().x + temp.x, getCenterPoint().y - temp.y);
            
            DrawingHelpers.drawLine(g2, dashLength, dashPoint, dashLineAngle);
            
            dashLineAngle -= angleBetweenDashes;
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
        // draw arm tail
        DrawingHelpers.drawLine(g2, getHoursArmLength() / 4, getCenterPoint(), angle + 180);
    }
    
    private void drawMinutesArm(Graphics2D g2, int minute, int second){
        
        g2.setColor(getMinutesArmColor());
        g2.setStroke(new BasicStroke(getMinutesArmThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        int temp_angle = 90 - (minute * 360 / 60);
        double angle = temp_angle - (second * ((360 / 60) * 1.0 / 60));
        
        DrawingHelpers.drawLine(g2, getMinutesArmLength(), getCenterPoint(), angle);
        // draw arm tail
        DrawingHelpers.drawLine(g2, getMinutesArmLength() / 4, getCenterPoint(), angle + 180);
    }

    private void drawSecondsArm(Graphics2D g2, int second){
        
        g2.setColor(getSecondsArmColor());
        g2.setStroke(new BasicStroke(getSecondsArmThickness(), BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        
        double angle = 90 - (second * 360 / 60);
        
        DrawingHelpers.drawLine(g2, getSecondsArmLength(), getCenterPoint(), angle);
        // draw arm tail
        DrawingHelpers.drawLine(g2, getSecondsArmLength() / 4, getCenterPoint(), angle + 180);
    }
    
    private void drawClockCenter(Graphics2D g2){
        
        g2.setColor(getCenterCircleColor());
        
        DrawingHelpers.fillCircle(g2, getCenterPoint(), getClockCenterCircleRadius());
    
    }
    
    private void drawClockBackground(Graphics2D g2){
        
        g2.setColor(getBackGroundColor());
        
        DrawingHelpers.fillCircle(g2, getCenterPoint(), getRadius());
        
    }
    
}
