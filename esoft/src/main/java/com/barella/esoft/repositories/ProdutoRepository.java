package com.barella.esoft.repositories;

import com.barella.esoft.models.ProductsModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ProdutoRepository extends JpaRepository<ProductsModel, UUID> {
}
