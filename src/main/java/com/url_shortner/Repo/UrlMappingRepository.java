package com.url_shortner.Repo;

import com.url_shortner.Model.UrlMapping;
import com.url_shortner.Model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UrlMappingRepository extends JpaRepository<UrlMapping,Integer> {
    List<UrlMapping> findByUser(Users users);
    UrlMapping findByShortUrl(String shortUrl);
}
