package udc.aula16aps.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import udc.aula16aps.entity.Product;
import udc.aula16aps.service.ProductService;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/produtos")
public class ProductController {


    private final ProductService productService;
    @GetMapping
    public ResponseEntity<List<Product>> findAll(){
       return    productService.getAllProducts();
    }


    @PostMapping
    public ResponseEntity<Product> save(@RequestBody Product product){
        return productService.salvarProduto(product);

    }

    @PutMapping
    public ResponseEntity<Product> update(@RequestBody Long id, @RequestBody Product product){
        return productService.atualizarProduto(id, product);

    }

    @DeleteMapping
    public ResponseEntity<String> delete(@RequestBody Long id){
        return productService.deletarProduto(id);
    }

}
