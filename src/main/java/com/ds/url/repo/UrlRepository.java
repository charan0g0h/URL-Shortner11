package com.ds.url.repo;



import org.springframework.data.jpa.repository.JpaRepository;

import com.ds.url.entity.Url;

public interface UrlRepository extends JpaRepository<Url, Long> {

    Url findByShortCode(String shortCode);
    Url findByLongUrl(String longUrl);

}
