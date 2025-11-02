package urlshortener.Encurtador.de.URL.controller;

import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import urlshortener.Encurtador.de.URL.dto.RequestUrlDTO;
import urlshortener.Encurtador.de.URL.dto.ResponseUrlDTO;
import urlshortener.Encurtador.de.URL.service.UrlService;

import java.io.IOException;

@Controller
@RequestMapping("/api")
public class UrlController {
    private final UrlService service;

    public UrlController(UrlService service) {
        this.service = service;
    }

    @PostMapping("/shorten-url")
    @ResponseBody
    public ResponseEntity<ResponseUrlDTO> shorten(@RequestBody RequestUrlDTO dto) {
        return ResponseEntity.ok(service.shorten(dto));
    }

    @GetMapping("/{shortCode}")
    public void redirect(@PathVariable String shortCode, HttpServletResponse response) throws IOException {
        String originalUrl = service.redirect(shortCode);
        response.sendRedirect(originalUrl);
    }
}
