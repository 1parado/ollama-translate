package org.paradox.ollamatranslate;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/translate")
@CrossOrigin(origins = "*")
public class TranslateController {

    private final OllamaService ollamaService;

    public TranslateController(OllamaService ollamaService) {
        this.ollamaService = ollamaService;
    }

    @PostMapping
    public String translate(@RequestBody String text) {
        return ollamaService.translate(text);
    }
}
