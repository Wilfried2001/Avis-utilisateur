package com.dev.wizzy.avis.controllers;

import com.dev.wizzy.avis.Configs.JwtService;
import com.dev.wizzy.avis.Dto.AuthenticationDto;
import com.dev.wizzy.avis.models.Utilisateur;
import com.dev.wizzy.avis.services.UtilisateurService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping( consumes = "application/json")
public class UtilisateurController {
    private final AuthenticationManager  authenticationManager;
    private final UtilisateurService utilisateurService;
    private JwtService jwtService;

    public UtilisateurController(UtilisateurService utilisateurService, AuthenticationManager authenticationManager, JwtService jwtService) {
        this.utilisateurService = utilisateurService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }


    @PostMapping("/api/inscription")
    public void inscription(@RequestBody Utilisateur utilisateur){
        this.utilisateurService.inscription(utilisateur);
    } @PostMapping("/api/activation")
    public void activation(@RequestBody Map<String, String> activationRequest){
        this.utilisateurService.activation(activationRequest);
    }
    @PostMapping("/api/connexion")
    public Map<String, String> connexion(@RequestBody AuthenticationDto authenticationDto){
       final Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(authenticationDto.username(), authenticationDto.password())
        );
       if (authenticate.isAuthenticated()) {
          return  this.jwtService.generate(authenticationDto.username());
       }
        return null;
    }
}
