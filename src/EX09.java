import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.stereotype.Service;

@Service
@EnableCaching
public class EX09 {

    @Cacheable(value = "produtos", key = "#id")
    public String buscarProduto(Long id) {
        System.out.println("Consultando no banco de dados para o ID: " + id);
        return "Produto #" + id;
    }
}