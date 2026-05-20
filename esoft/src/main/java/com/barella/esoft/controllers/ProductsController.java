package com.barella.esoft.controllers;

import com.barella.esoft.models.ProductsModel;
import com.barella.esoft.services.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/products")
public class ProductsController {
    @Autowired
    private ProductService productService;
    @PostMapping
    public ProductsModel criarProduto(@RequestBody ProductsModel productsModel) {
        return productService.criarProduto(productsModel);
    }
    @GetMapping
    public List<ProductsModel> listarProdutos() {
        return  productService.listarProdutos();
    }
}
