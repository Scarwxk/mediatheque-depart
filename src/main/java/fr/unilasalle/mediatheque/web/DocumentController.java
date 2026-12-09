package fr.unilasalle.mediatheque.web;

import fr.unilasalle.mediatheque.modele.Document;
import fr.unilasalle.mediatheque.modele.Emprunt;
import fr.unilasalle.mediatheque.service.DocumentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService documentService;

    public DocumentController(DocumentService documentService) {
        this.documentService = documentService;
    }

    @GetMapping
    public List<Document> lister() {
        return documentService.lister();
    }

    @PostMapping("/{id}/emprunt")
    public Emprunt emprunter(@PathVariable Long id, @RequestParam String emprunteur) {
        return documentService.emprunter(id, emprunteur);
    }

    @PostMapping("/{id}/retour")
    public Document retourner(@PathVariable Long id) {
        return documentService.retourner(id);
    }
}
