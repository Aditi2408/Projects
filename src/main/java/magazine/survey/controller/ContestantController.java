package magazine.survey.controller;

import magazine.survey.model.Contestant;
import magazine.survey.model.Reaction;
import magazine.survey.repository.ContestantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class ContestantController {

    private final ContestantRepository repository;

    public ContestantController(ContestantRepository repository) {
        this.repository = repository;
    }

    // Save contestant
    @PostMapping("/contestants")
    public Contestant addContestant(@RequestBody Contestant contestant) {
        return repository.save(contestant);
    }

    // Get all contestants
    @GetMapping("/contestants")
    public List<Contestant> getAllContestants() {
        return repository.findAll();
    }

    // Get stats for pie chart
    @GetMapping("/stats")
    public Map<String, Long> getStats() {
        Map<String, Long> stats = new HashMap<>();
        for (Reaction r : Reaction.values()) {
            stats.put(r.name(), repository.findAll().stream()
                    .filter(c -> c.getReaction() == r)
                    .count());
        }
        return stats;
    }
}