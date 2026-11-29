package io.github.marleenfelber.poleroid.move;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/* Controller = the "waiter"; takes requests from outside (browser, frontend),
   passes them to the service ("kitchen") and returns the answer - no own logic */
@RestController // controller for REST API; Spring automatically converts return values to JSON
@RequestMapping("/api/moves") // all endpoints in this class start with /api/moves
public class MoveController {

    // controller needs service
    private final MoveService moveService;

    // Dependency Injection = Spring automatically passes the service (same as service ← repository).
    public MoveController(MoveService moveService) {
        this.moveService = moveService;
    }

    // GET /api/moves returns a list of all moves
    @GetMapping
    public List<MoveDto> getAll() {
        return moveService.findAll(); // only asks the service, no own logic
    }

    // GET /api/moves/{id} returns one move, e.g. /api/moves/1
    @GetMapping("/{id}") // {id} = placeholder in URL
    public MoveDto getById(@PathVariable Long id) { // @PathVariable takes the value at {id} from URL
        return moveService.findById(id);
    }
}