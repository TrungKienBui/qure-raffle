package org.example.qurerafflesystem.Repositories;

import org.example.qurerafflesystem.Models.Gift;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GiftRepository extends JpaRepository<Gift, Long> {
    
}
