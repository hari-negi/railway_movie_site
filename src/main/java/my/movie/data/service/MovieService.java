package my.movie.data.service;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class MovieService {

    @Value("${omdb.api.key}")
    private String apiKey;


    private final RestTemplate restTemplate = new RestTemplate();

    public String fetchMovie(String title) {
        String url = "https://www.omdbapi.com/?t=" + title + "&apikey=" + apiKey;
        return restTemplate.getForObject(url, String.class);
    }
}

