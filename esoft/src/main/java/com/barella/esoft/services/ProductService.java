package com.barella.esoft.services;

import com.barella.esoft.models.ProductsModel;
import com.barella.esoft.repositories.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    private ProdutoRepository produtoRepository;

    public ProductsModel criarProduto(ProductsModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public List<ProductsModel> listarProdutos() {
        return produtoRepository.findAll();
    }
}
