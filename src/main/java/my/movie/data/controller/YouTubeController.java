package my.movie.data.controller;

import my.movie.data.service.YouTubeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trailer")
public class YouTubeController {

    private final YouTubeService youTubeService;

    public YouTubeController(YouTubeService youTubeService) {
        this.youTubeService = youTubeService;
    }

    @GetMapping
    public ResponseEntity<String> getTrailer(@RequestParam String title) {
        String trailerData = youTubeService.fetchTrailer(title);
        return ResponseEntity.ok(trailerData);
    }
}

