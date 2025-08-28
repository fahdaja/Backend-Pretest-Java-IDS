package com.Transaction.Api.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.Transaction.Api.Entity.Status;
import org.springframework.stereotype.Repository;

@Repository
public interface StatusRepository extends JpaRepository<Status, Long> {}
