package com.ds.url.controll;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import com.ds.url.service.UrlService;

@Controller
public class UrlController {

    @Autowired
    UrlService service;

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/shorten")
    @ResponseBody
    public String shorten(@RequestParam("url") String url) {
        return "http://localhost:9091/" + service.shortenUrl(url);
    }

    // ✅ Block favicon.ico from hitting the /{code} route
    @GetMapping("/favicon.ico")
    @ResponseBody
    public ResponseEntity<Void> favicon() {
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{code}")
    public String redirect(@PathVariable("code") String code) {
        try {
            return "redirect:" + service.getOriginalUrl(code);
        } catch (RuntimeException e) {
            // ✅ Redirect to home instead of crashing
            return "redirect:/";
        }
    }
}