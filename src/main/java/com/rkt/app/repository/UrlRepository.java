package com.rkt.app.repository;

import com.rkt.app.entity.UrlEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface UrlRepository extends JpaRepository<UrlEntity,Long> {

    @Query(value = "select * from url where status= true" , nativeQuery = true)
    List<UrlEntity> findAllByStatus();
}
