package tn.enicarthage.projetspring.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import tn.enicarthage.projetspring.dto.RecommandationDTO;
import tn.enicarthage.projetspring.service.EtudiantService;

import java.util.List;

@RestController
@RequestMapping("/api/recommandation-avancee")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class RecommandationAvanceeController {

    private final EtudiantService etudiantService;

    @GetMapping("/{email}")
    @PreAuthorize("hasRole('ETUDIANT')")
    public ResponseEntity<List<RecommandationDTO>> recommander(@PathVariable String email) {
        return ResponseEntity.ok(etudiantService.getRecommandations(email));
    }
}