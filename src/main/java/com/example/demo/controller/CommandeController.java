package com.example.demo.controller;

import com.example.demo.model.Commande;
import com.example.demo.service.CommandeService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {

    private final CommandeService commandeService;

    public CommandeController(CommandeService commandeService) {
        this.commandeService = commandeService;
    }

    @PostMapping
    @PreAuthorize("hasRole('INFIRMIER')")
    public Commande createCommande(@RequestParam Long lotId, @RequestParam int quantite, Authentication auth) {
        String email = auth.getName();
        return commandeService.createCommande(lotId, email, quantite);
    }

}