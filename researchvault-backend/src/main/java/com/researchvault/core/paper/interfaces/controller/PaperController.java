package com.researchvault.core.paper.interfaces.controller;

import com.researchvault.core.paper.application.dto.PaperResponse;
import com.researchvault.core.paper.application.service.PaperService;
import java.net.URI;
import java.util.List;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/papers")
public class PaperController {

    private final PaperService paperService;

    public PaperController(PaperService paperService) {
        this.paperService = paperService;
    }

    @GetMapping
    public List<PaperResponse> fetchByList() {
        return paperService.fetchByList();
    }

   @PostMapping(consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
   public ResponseEntity<PaperResponse> create(@RequestPart("file") MultipartFile file,
       @RequestParam String title, @RequestParam(required = false) List<String> authors,
       @RequestParam int year) {

       PaperResponse created = paperService.create(file, title, authors, year);
       return ResponseEntity.created(URI.create("/api/papers/" + created.id())).body(created);

   }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        paperService.delete(id);
        return ResponseEntity.noContent().build();
    }


}
