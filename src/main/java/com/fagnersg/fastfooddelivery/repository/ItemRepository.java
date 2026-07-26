package com.fagnersg.fastfooddelivery.repository;

import com.fagnersg.fastfooddelivery.domain.Item;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ItemRepository extends JpaRepository<Item, Long> {
}
