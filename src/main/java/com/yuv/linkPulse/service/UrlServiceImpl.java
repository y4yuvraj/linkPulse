package com.yuv.linkPulse.service;

import com.yuv.linkPulse.entity.UrlMapping;
import com.yuv.linkPulse.repo.UrlRepository;
import com.yuv.linkPulse.util.Base62Encoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UrlServiceImpl implements UrlService {

    private final UrlRepository repository;
    private final Base62Encoder encoder;

    public UrlServiceImpl(UrlRepository repository,
                          Base62Encoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public String shortenUrl(String longUrl) {

        // Duplicate handling
        Optional<UrlMapping> existing =
                repository.findByLongUrl(longUrl);

        if (existing.isPresent()) {
            return existing.get().getShortCode();
        }

        // Save initial entity
        UrlMapping entity = new UrlMapping();
        entity.setLongUrl(longUrl);

        entity = repository.save(entity);

        // Generate short code
        String shortCode = encoder.encode(entity.getId());

        entity.setShortCode(shortCode);

        repository.save(entity);

        return shortCode;
    }

    @Override
    public String getOriginalUrl(String shortCode) {

        return repository.findByShortCode(shortCode)
                .map(UrlMapping::getLongUrl)
                .orElseThrow(() ->
                        new RuntimeException("URL not found"));
    }
}