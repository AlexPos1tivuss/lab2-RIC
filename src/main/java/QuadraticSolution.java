
package com.example.quadraticsolver;

public class QuadraticSolution {
    private boolean hasRealSolutions;
    private Double x1;
    private Double x2;
    private String message;
    
    public QuadraticSolution() {}
    
    public QuadraticSolution(boolean hasRealSolutions, Double x1, Double x2, String message) {
        this.hasRealSolutions = hasRealSolutions;
        this.x1 = x1;
        this.x2 = x2;
        this.message = message;
    }
    
    public boolean isHasRealSolutions() {
        return hasRealSolutions;
    }
    
    public void setHasRealSolutions(boolean hasRealSolutions) {
        this.hasRealSolutions = hasRealSolutions;
    }
    
    public Double getX1() {
        return x1;
    }
    
    public void setX1(Double x1) {
        this.x1 = x1;
    }
    
    public Double getX2() {
        return x2;
    }
    
    public void setX2(Double x2) {
        this.x2 = x2;
    }
    
    public String getMessage() {
        return message;
    }
    
    public void setMessage(String message) {
        this.message = message;
    }
}
