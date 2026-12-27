package teste.entrevista.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import teste.entrevista.Service.TransacoesService;
import teste.entrevista.database.TransacaoRequest;
import teste.entrevista.database.TransacaoResponse;

import java.util.List;

@RestController
@RequestMapping("/transacao")
@RequiredArgsConstructor
public class TransacoesController {

    private final TransacoesService transacoesService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<TransacaoResponse> mostrar() {
        return transacoesService.findAll();

    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public void cadastrar(@Valid @RequestBody TransacaoRequest transacaoRequest) {

        transacoesService.cadastrarTransacao(transacaoRequest);

    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletartransacao(@Valid @PathVariable Integer id) {
        transacoesService.deletar(id);
    }

    @GetMapping("/relatorio")
    public ResponseEntity<?> relatorioUltimoMinuto() {

        return ResponseEntity.ok(
                transacoesService.relatorioUltimoMinuto()
        );
    }

}
