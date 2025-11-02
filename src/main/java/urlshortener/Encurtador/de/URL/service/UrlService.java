package urlshortener.Encurtador.de.URL.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import urlshortener.Encurtador.de.URL.dto.RequestUrlDTO;
import urlshortener.Encurtador.de.URL.dto.ResponseUrlDTO;
import urlshortener.Encurtador.de.URL.entity.Url;
import urlshortener.Encurtador.de.URL.repository.UrlRepository;

import java.time.LocalDateTime;
import java.util.Random;

@Service
public class UrlService {
    private final UrlRepository repository;

    @Value("${app.base-url:http://localhost:8080/api}")
    private String baseUrl;

    public UrlService(UrlRepository repository) {
        this.repository = repository;
    }

    public ResponseUrlDTO shorten(RequestUrlDTO request) {
        String shortCode = generateCode(5, 10);
        LocalDateTime expiration = LocalDateTime.now().plusDays(7); // expira em 7 dias

        Url url = new Url(request.url(), shortCode, expiration);
        repository.save(url);

        return new ResponseUrlDTO(baseUrl + "/" + shortCode);
    }

    public String redirect(String shortCode) {
        Url url = repository.findByShortCode(shortCode)
                .filter(u -> u.getExpirationDate().isAfter(LocalDateTime.now()))
                .orElseThrow(() -> new RuntimeException("URL not found or expired"));

        return url.getOriginalUrl();
    }

    private String generateCode(int min, int max) {
        int length = new Random().nextInt(max - min + 1) + min;
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        Random random = new Random();

        for (int i = 0; i < length; i++)
            sb.append(chars.charAt(random.nextInt(chars.length())));

        return sb.toString();
    }
}
