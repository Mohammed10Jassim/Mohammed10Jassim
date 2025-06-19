package com.pdf.PdfExample.entity.repository;

import com.pdf.PdfExample.entity.PdfFile;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PdfFileRepository extends JpaRepository<PdfFile,Long> {
}
