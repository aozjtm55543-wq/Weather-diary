package zerobase.weather.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import zerobase.weather.domain.Diary;
import zerobase.weather.repository.DiaryRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional

public class DiaryService {

    private final WeatherService weatherService;
    private final DiaryRepository diaryRepository;

    public void createDiary(LocalDate date, String text, String ignoreWeather) {
        String weather = weatherService.weatherText(date);

        Diary diary = Diary.builder()
                .date(date)
                .text(text)
                .weather(weather)
                .build();

        diaryRepository.save(diary);
    }


    public List<Diary> readDiary(LocalDate date) {
        return diaryRepository.findAllByDate(date);
    }

    public List<Diary> readDiaries(LocalDate start, LocalDate end) {
        return diaryRepository.findAllByDateBetween(start, end);
    }

    public void updateDiary(LocalDate date, String text) {
        Diary diary = diaryRepository.findAllByDate(date).get(0);
        diary.setText(text);
    }

    public void deleteDiary(LocalDate date) {
        diaryRepository.deleteAllByDate(date);
    }
}
