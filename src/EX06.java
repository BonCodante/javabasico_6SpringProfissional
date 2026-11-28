import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EX06 {

    @Operation(summary = "Busca um produto pelo ID", description = "Retorna os detalhes do produto caso exista no banco.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Produto encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Produto não encontrado para o ID informado")
    })
    @GetMapping("/produtos/{id}")
    public ResponseEntity<String> buscarPorId(@PathVariable Long id) {
        if (id == 1L) {
            return ResponseEntity.ok("Produto: Notebook Dell");
        }
        return ResponseEntity.notFound().build();
    }
}