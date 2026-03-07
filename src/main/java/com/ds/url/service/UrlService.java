package com.ds.url.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ds.url.entity.Base62Encoder;
import com.ds.url.entity.Url;
import com.ds.url.repo.UrlRepository;

@Service
public class UrlService {

    @Autowired
    private UrlRepository repository;
    
   
    @Transactional  // ✅ ensures both saves are in one transaction
    public String shortenUrl(String longUrl) {
    	
    	Url existing = repository.findByLongUrl(longUrl);
        if (existing != null) {
            System.out.println("✅ URL already exists, returning existing short code: " + existing.getShortCode());
            return existing.getShortCode();
        }
        
        Url url = new Url();
        url.setLongUrl(longUrl);
        url = repository.save(url);         // Save to get the auto-generated ID

        String shortCode = Base62Encoder.encode(url.getId());
        url.setShortCode(shortCode);
        repository.save(url);               // Save the shortCode

        System.out.println("Saved short code: " + shortCode + " for ID: " + url.getId());
        return shortCode;
    }

    public String getOriginalUrl(String shortCode) {
        Url url = repository.findByShortCode(shortCode);
        if (url == null) {
            throw new RuntimeException("Short URL not found for code: " + shortCode); // better log
        }
        return url.getLongUrl();
    }
}