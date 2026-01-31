package zerobase.weather.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import java.util.List;

@Getter
@JsonIgnoreProperties(ignoreUnknown = true)
public class OpenWeatherResponse {

    private List<WeatherInfo> weather;
    private MainInfo main;

    @Getter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class WeatherInfo {
        private String main;
        private String description;
    }

    @Getter
    @JsonIgnoreProperties(ignoreUnknown = true)
    public static class MainInfo {
        private Double temp;
    }
}
