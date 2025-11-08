
package com.example.quadraticsolver;

import org.springframework.stereotype.Service;

@Service
public class QuadraticService {
    
    public QuadraticSolution solve(QuadraticEquation equation) {
        double a = equation.getA();
        double b = equation.getB();
        double c = equation.getC();
        
        if (a == 0) {
            if (b == 0) {
                if (c == 0) {
                    return new QuadraticSolution(false, null, null, "Бесконечное множество решений");
                } else {
                    return new QuadraticSolution(false, null, null, "Нет решений");
                }
            } else {
                double x = -c / b;
                return new QuadraticSolution(true, x, null, "Линейное уравнение, одно решение");
            }
        }
        
        double discriminant = b * b - 4 * a * c;
        
        if (discriminant < 0) {
            return new QuadraticSolution(false, null, null, "Дискриминант отрицательный, действительных корней нет");
        } else if (discriminant == 0) {
            double x = -b / (2 * a);
            return new QuadraticSolution(true, x, x, "Один корень (дискриминант = 0)");
        } else {
            double sqrtDiscriminant = Math.sqrt(discriminant);
            double x1 = (-b + sqrtDiscriminant) / (2 * a);
            double x2 = (-b - sqrtDiscriminant) / (2 * a);
            return new QuadraticSolution(true, x1, x2, "Два различных корня");
        }
    }
}
