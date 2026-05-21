/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gerenciamento.main.controller;

import com.gerenciamento.main.model.UserRequestDTO;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

/**
 *
 * @author Aluno
 */
@Controller 
public class AuthController {
    
    @GetMapping("/")
    public String home(
    
    ){ 
        return "index";
    }
    @GetMapping("/login")
    public String login(
       Model model
    ){
         UserRequestDTO credentials = new UserRequestDTO();
            model.addAttribute("credentials", credentials);
        return "login";
    }
    
    @PostMapping("/logar")
    public String logar(
            @ModelAttribute UserRequestDTO credentials,
           HttpSession session
    ){
        
        session.setAttribute("email", credentials.getEmail());
     return "redirect:/";   
        
    }
    
}


