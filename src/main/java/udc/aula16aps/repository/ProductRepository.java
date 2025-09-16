package udc.aula16aps.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import udc.aula16aps.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product,Long> {


}
