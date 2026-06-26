package com.dev.wizzy.avis.services;

import com.dev.wizzy.avis.TypeRole;
import com.dev.wizzy.avis.models.Role;
import com.dev.wizzy.avis.models.Utilisateur;
import com.dev.wizzy.avis.models.Validation;
import com.dev.wizzy.avis.repositorys.UtilisateurRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Map;
import java.util.Optional;

@Service

public class UtilisateurService implements UserDetailsService {
    private final  UtilisateurRepository utilisateurRepository;
    private final   BCryptPasswordEncoder passwordEncoder;

    private final ValidationService validationService;


    public UtilisateurService(UtilisateurRepository utilisateurRepository, BCryptPasswordEncoder passwordEncoder, ValidationService validationService) {
        this.utilisateurRepository = utilisateurRepository;
        this.passwordEncoder = passwordEncoder;
        this.validationService = validationService;
    }


    public void inscription(Utilisateur utilisateur) {
        if(!utilisateur.getEmail().contains("@")){
            throw new IllegalArgumentException("L'email doit contenir un '@'");
        } if(!utilisateur.getEmail().contains(".")){
            throw new IllegalArgumentException("L'email doit contenir un '.'");
        }
        Optional <Utilisateur> utilisateurOptional = this.utilisateurRepository.findByEmail(utilisateur.getEmail());
        if(utilisateurOptional.isPresent()){
            throw new IllegalArgumentException("L'email est déjà utilisé");
        }
         String passwordCrypted =   this.passwordEncoder.encode(utilisateur.getPassword());
         utilisateur.setPassword(passwordCrypted);
        Role roleUtilisateur = new Role();
        roleUtilisateur.setLibelle(TypeRole.USER);
        utilisateur.setRole(roleUtilisateur);

         utilisateur = this.utilisateurRepository.save(utilisateur);
            this.validationService.enregistrerValidation(utilisateur);
    }

    public void activation(Map<String, String> activationRequest) {
        Validation validation =  this.validationService.lireEnfonctionDuCode(activationRequest.get("code"));
        if(Instant.now().isAfter(validation.getExpiration())){
            throw new RuntimeException("Le code de validation a expiré");
        }
        Utilisateur utilisateurActiver =   this.utilisateurRepository.findById(validation.getUtilisateur().getId()).orElseThrow(() -> new RuntimeException("Utilisateur non trouvé"));
        utilisateurActiver.setActif(true);
        this.utilisateurRepository.save(utilisateurActiver);
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return this.utilisateurRepository.findByEmail(username).orElseThrow(() -> new UsernameNotFoundException("Utilisateur non trouvé"));
    }
}
