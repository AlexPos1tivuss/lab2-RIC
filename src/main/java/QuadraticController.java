
package com.example.quadraticsolver;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class QuadraticController {
    
    @Autowired
    private QuadraticService quadraticService;
    
    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("equation", new QuadraticEquation());
        return "index";
    }
    
    @PostMapping("/solve")
    public String solve(@ModelAttribute QuadraticEquation equation, Model model) {
        QuadraticSolution solution = quadraticService.solve(equation);
        model.addAttribute("equation", equation);
        model.addAttribute("solution", solution);
        return "index";
    }
    
    @PostMapping("/api/solve")
    @ResponseBody
    public QuadraticSolution solveApi(@RequestBody QuadraticEquation equation) {
        return quadraticService.solve(equation);
    }
}
