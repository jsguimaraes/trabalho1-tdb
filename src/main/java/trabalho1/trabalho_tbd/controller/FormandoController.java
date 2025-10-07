package trabalho1.trabalho_tbd.controller;

import java.util.List;
import java.util.concurrent.TimeUnit;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import trabalho1.trabalho_tbd.domain.Formando;
import trabalho1.trabalho_tbd.repository.FormandoRepository;

@RestController
@RequestMapping("/formandos")
public class FormandoController {

    private final FormandoRepository formandoRepository;
    private final RedisTemplate<String, Object> redisTemplate;

    public FormandoController(FormandoRepository repository, RedisTemplate<String, Object> redisTemplate) {
        this.formandoRepository = repository;
        this.redisTemplate = redisTemplate;
    }

    // Endpoint para popular o banco com alguns dados de exemplo
    @PostMapping("/popular")
    public String popularDados() {
        formandoRepository.save(new Formando(null, "Jaime Guimarães", "Ciência da Computação", "T1"));
        formandoRepository.save(new Formando(null, "Annie Silva", "Engenharia de Software", "T2"));
        formandoRepository.save(new Formando(null, "John Marcel", "Ciência da Computação", "T1"));
        formandoRepository.save(new Formando(null, "Igor Avila", "Sistemas de Informação", "T3"));
        return "Dados de exemplo inseridos!";
    }

    // Endpoint para a NamedQuery
    @GetMapping("/busca")
    public List<Formando> buscarPorCursoOuTurma(@RequestParam String filtro) {
        return formandoRepository.findByCursoOrTurma(filtro, filtro);
    }

    // Relatório com Cache no Redis
    @SuppressWarnings("unchecked")
    @GetMapping("/relatorio/por-curso")
    public List<Object[]> getRelatorioFormandosPorCurso() {
        final String CACHE_KEY = "relatorio:formandos-por-curso";
        List<Object[]> relatorio = (List<Object[]>) redisTemplate.opsForValue().get(CACHE_KEY);

        if (relatorio == null) {
            System.out.println("Buscando do BANCO DE DADOS...");
            relatorio = formandoRepository.countFormandosPorCurso();
            redisTemplate.opsForValue().set(CACHE_KEY, relatorio, 15, TimeUnit.MINUTES);
        } else {
            System.out.println("Buscando do CACHE (Redis)...");
        }
        return relatorio;
    }

    // Paginação
    @GetMapping
    public Page<Formando> listarPaginado(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "2") int size
    ) {
        PageRequest pageable = PageRequest.of(page, size);
        return formandoRepository.findAll(pageable);
    }

    // Cache por curso com TTL
    @SuppressWarnings("unchecked")
    @GetMapping("/curso/{nomeCurso}")
    public List<Formando> getFormandosPorCursoComCache(@PathVariable String nomeCurso) {
        final String CACHE_KEY = "formandos:curso:" + nomeCurso;
        List<Formando> formandos = (List<Formando>) redisTemplate.opsForValue().get(CACHE_KEY);

        if (formandos == null) {
            System.out.println("Buscando do BANCO DE DADOS (por curso)...");
            formandos = formandoRepository.findByCursoOrTurma(nomeCurso, ""); 
            redisTemplate.opsForValue().set(CACHE_KEY, formandos, 1, TimeUnit.MINUTES);
        } else {
             System.out.println("Buscando do CACHE (Redis - por curso)...");
        }
        return formandos;
    }
}