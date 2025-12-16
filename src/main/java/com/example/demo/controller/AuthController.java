package com.example.demo.controller;

import com.example.demo.model.Grossiste;
import com.example.demo.model.Infirmier;
import com.example.demo.model.PharmacistHopital;
import com.example.demo.model.Utilisateur;
import com.example.demo.repository.UtilisateurRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UtilisateurRepository utilisateurRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UtilisateurRepository utilisateurRepository, PasswordEncoder passwordEncoder) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/register")
    public String register(
            @RequestParam String nom,
            @RequestParam String prenom,
            @RequestParam String email,
            @RequestParam String motDePasse,
            @RequestParam String type,
            @RequestParam(required = false) String extra
    ) {
        if (utilisateurRepository.findByEmail(email).isPresent()) {
            return "User already exists";
        }

        Utilisateur utilisateur;
        String encoded = passwordEncoder.encode(motDePasse);
        switch (type) {
            case "Grossiste":
                utilisateur = new Grossiste(nom, prenom, email, encoded, extra == null ? "" : extra);
                break;
            case "Infirmier":
                utilisateur = new Infirmier(nom, prenom, email, encoded, extra == null ? "" : extra);
                break;
            case "PharmacistHopital":
                utilisateur = new PharmacistHopital(nom, prenom, email, encoded, extra == null ? "" : extra);
                break;
            default:
                return "Unknown user type";
        }

        utilisateurRepository.save(utilisateur);
        return "User registered successfully";
    }
}