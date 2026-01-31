package zerobase.weather.scheduler;

import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import zerobase.weather.service.WeatherService;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class WeatherScheduler {

    private final WeatherService weatherService;

    @Scheduled(cron = "0 0 1 * * *")
    public void saveTodayWeatherAt1am() {
        weatherService.fetchAndSave(LocalDate.now());
    }
}
