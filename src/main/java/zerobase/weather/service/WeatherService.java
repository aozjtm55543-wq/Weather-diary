package zerobase.weather.service;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.util.UriComponentsBuilder;
import zerobase.weather.domain.OpenWeatherResponse;
import zerobase.weather.domain.Weather;
import zerobase.weather.repository.WeatherRepository;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class WeatherService {

    private final WeatherRepository weatherRepository;

    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.city:Seoul}")
    private String city;

    @Value("${weather.units:metric}")
    private String units;

    @Value("${weather.lang:kr}")
    private String lang;

    private final RestTemplate restTemplate = new RestTemplate();

    public Weather getOrFetchWeather(LocalDate date) {
        return weatherRepository.findByDate(date)
                .orElseGet(() -> fetchAndSave(date));
    }

    public Weather fetchAndSave(LocalDate date) {
        String url = UriComponentsBuilder
                .fromHttpUrl("https://api.openweathermap.org/data/2.5/weather")
                .queryParam("q", city)
                .queryParam("appid", apiKey)
                .queryParam("units", units)
                .queryParam("lang", lang)
                .toUriString();

        OpenWeatherResponse res = restTemplate.getForObject(url, OpenWeatherResponse.class);

        if (res == null || res.getWeather() == null || res.getWeather().isEmpty() || res.getMain() == null) {
            throw new IllegalStateException("weather api response is empty");
        }

        Weather w = Weather.builder()
                .date(date)
                .main(res.getWeather().get(0).getMain())
                .description(res.getWeather().get(0).getDescription())
                .temp(res.getMain().getTemp())
                .build();

        return weatherRepository.save(w);
    }

    public String weatherText(LocalDate date) {
        Weather w = getOrFetchWeather(date);
        return w.getDescription() + " / " + w.getTemp() + "°C";
    }
}
