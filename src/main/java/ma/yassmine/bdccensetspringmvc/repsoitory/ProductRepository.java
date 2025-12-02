package ma.yassmine.bdccensetspringmvc.repsoitory;

import ma.yassmine.bdccensetspringmvc.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
