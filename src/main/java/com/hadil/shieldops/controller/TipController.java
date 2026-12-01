package com.hadil.shieldops.controller;

import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class TipController {

    private static final List<String> TIPS = List.of(
        "Activez l'authentification multifacteur (MFA) sur tous vos comptes.",
        "Ne commitez jamais de secrets : utilisez un coffre ou les secrets CI/CD.",
        "Mettez à jour vos dépendances : la plupart des failles exploitées sont connues.",
        "Appliquez le principe du moindre privilège, y compris dans vos conteneurs.",
        "Vérifiez l'expéditeur et les liens avant de cliquer : le phishing reste le vecteur n°1.",
        "Chiffrez les données sensibles au repos et en transit (TLS).",
        "Journalisez et supervisez : on ne protège pas ce qu'on ne voit pas.",
        "Sauvegardez selon la règle 3-2-1 et testez vos restaurations."
    );

    private final SecureRandom random = new SecureRandom();

    @GetMapping("/tips")
    public List<String> allTips() {
        return TIPS;
    }

    @GetMapping("/tips/random")
    public Map<String, String> randomTip() {
        return Map.of("tip", TIPS.get(random.nextInt(TIPS.size())));
    }

    @GetMapping("/status")
    public Map<String, Object> status() {
        return Map.of(
            "application", "ShieldOps",
            "status", "UP",
            "securityPipeline", List.of("Gitleaks", "SonarCloud", "Trivy", "OWASP ZAP")
        );
    }
}