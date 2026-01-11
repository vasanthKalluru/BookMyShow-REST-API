package org.vasanth.bookmyshow.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.vasanth.bookmyshow.models.Payment;

//@Repository is optional and springboot framework detects it as repo
public interface PaymentRepository extends JpaRepository<Payment,Long> {
}
