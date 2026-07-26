package com.fagnersg.fastfooddelivery.repository;

import com.fagnersg.fastfooddelivery.domain.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
