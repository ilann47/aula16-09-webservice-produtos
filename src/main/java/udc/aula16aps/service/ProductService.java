package udc.aula16aps.service;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.dao.DataAccessException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import udc.aula16aps.entity.Product;
import udc.aula16aps.repository.ProductRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
@Log4j2
public class ProductService {

    private final ProductRepository productRepository;


    public ResponseEntity<Product> salvarProduto(Product product)
    {
        try {
            if (product.getName().equals("Otario")) {
                log.error("Nao pode otarios aqui");
                return ResponseEntity.badRequest().build();

            }
            Product savedProduct = productRepository.save(product);

            return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    public ResponseEntity<List<Product>> getAllProducts() {
        try {

            List<Product> products = productRepository.findAll();

            if (products.isEmpty()) {
                return ResponseEntity.noContent().build();
            }

            return ResponseEntity.ok(products);

        } catch (DataAccessException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }



    public ResponseEntity<String> deletarProduto(Long id) {
        try {

            if (id == null || id <= 0) {
                return ResponseEntity.badRequest().body("ID inválido");
            }

            if (!productRepository.existsById(id)) {
                return ResponseEntity.notFound().build();
            }

            productRepository.deleteById(id);

            return ResponseEntity.ok("Produto deletado com sucesso");


        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Erro inesperado");
        }
    }

    public ResponseEntity<Product> atualizarProduto(Long id, @Valid Product product) {
        try {

            if (id == null || id <= 0) {
                log.error("ID inválido para atualização: {}", id);
                return ResponseEntity.badRequest().build();
            }

            Optional<Product> existingProduct = productRepository.findById(id);
            if (existingProduct.isEmpty()) {
                log.error("Produto não encontrado para atualização. ID: {}", id);
                return ResponseEntity.notFound().build();
            }

            if (product.getName().equals("Otario")) {
                log.error("Nao pode otarios aqui");
                return ResponseEntity.badRequest().build();

            }

            Product productToUpdate = existingProduct.get();
            productToUpdate.setName(product.getName());
            productToUpdate.setDescription(product.getDescription());
            productToUpdate.setPreco(product.getPreco());
            Product updatedProduct = productRepository.save(productToUpdate);

            return ResponseEntity.ok(updatedProduct);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }



}
