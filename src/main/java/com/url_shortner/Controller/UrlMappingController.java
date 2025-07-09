package com.url_shortner.Controller;


import com.url_shortner.Model.ClickEvent;
import com.url_shortner.Model.UrlMapping;
import com.url_shortner.Model.Users;
import com.url_shortner.Service.UrlMappingService;
import com.url_shortner.Service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Map;

@RestController
public class UrlMappingController {

    @Autowired
    private UrlMappingService urlMappingService;
    @Autowired
    private UserService userService;

    @PostMapping("/shorten")
    public ResponseEntity<UrlMapping> createShortUrl(@RequestBody Map<String, String> request, Principal principal){
        String originalUrl = request.get("originalUrl");
        Users user=userService.findByUsername(principal.getName());
        UrlMapping urlMapping=urlMappingService.createShortUrl(originalUrl,user);
        return ResponseEntity.ok(urlMapping);

    }

    @GetMapping("/Urls")
    public ResponseEntity<List<UrlMapping>> getAllUrls(Principal principal){
        Users users=userService.findByUsername(principal.getName());
        List<UrlMapping> urls =urlMappingService.getUrlByUser(users);
        return ResponseEntity.ok(urls);

    }

    @GetMapping("/analytics/{shortUrl}")
    public ResponseEntity<List<ClickEvent>> getUrlAnalytics(@PathVariable String shortUrl ,@RequestParam("startDate") String startDate,
                                                            @RequestParam("endDate") String endDate){
        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ISO_DATE_TIME;
        LocalDateTime start=LocalDateTime.parse(startDate,dateTimeFormatter);
        LocalDateTime end=LocalDateTime.parse(endDate,dateTimeFormatter);
        List<ClickEvent> clickEvents=urlMappingService.getClickEventsByDate(shortUrl,start,end);
        return ResponseEntity.ok(clickEvents);
    }

    @GetMapping("totalClicks")
    public ResponseEntity<Map<LocalDate,Long>> getTotalClicksByDate(Principal principal,
                                                                    @RequestParam("startDate") String startDate,
                                                                    @RequestParam("endDate") String endDate){
//        DateTimeFormatter dateTimeFormatter=DateTimeFormatter.ISO_DATE_TIME;
        Users user=userService.findByUsername(principal.getName());
        LocalDate start = LocalDate.parse(startDate);
        LocalDate end = LocalDate.parse(endDate);
        Map<LocalDate,Long> totalClicks=urlMappingService.getTotalClicksByUserAndDate(user, start, end);
        return ResponseEntity.ok(totalClicks);
    }

}
