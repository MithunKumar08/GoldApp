package com.invoice.gen.InvoiceGenerator.repo;

import com.invoice.gen.InvoiceGenerator.entity.InvestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InvestRepo extends JpaRepository<InvestEntity,Long> {
}
