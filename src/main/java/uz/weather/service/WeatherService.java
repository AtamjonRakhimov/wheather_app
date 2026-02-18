package uz.weather.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.weather.domain.City;
import uz.weather.domain.User;
import uz.weather.domain.WeatherForecast;
import uz.weather.dto.WeatherForecastRequest;
import uz.weather.repository.CityRepository;
import uz.weather.repository.WeatherForecastRepository;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
public class WeatherService {

    private final WeatherForecastRepository weatherForecastRepository;
    private final CityRepository cityRepository;

    public WeatherService(WeatherForecastRepository weatherForecastRepository,
                          CityRepository cityRepository) {
        this.weatherForecastRepository = weatherForecastRepository;
        this.cityRepository = cityRepository;
    }

    public WeatherForecast createForecast(WeatherForecastRequest request) {
        City city = cityRepository.findById(request.getCityId())
                .orElseThrow(() -> new RuntimeException("City not found"));
        WeatherForecast wf = new WeatherForecast();
        wf.setCity(city);
        wf.setDate(request.getDate());
        wf.setMinTemperature(request.getMinTemperature());
        wf.setMaxTemperature(request.getMaxTemperature());
        wf.setDescription(request.getDescription());
        return weatherForecastRepository.save(wf);
    }

    public List<WeatherForecast> getForecastsForUserSubscriptions(User user, String period) {
        LocalDate today = LocalDate.now();
        LocalDate end;

        switch (period.toLowerCase()) {
            case "day":
            case "1day":
                end = today;
                break;
            case "week":
            case "1week":
                end = today.plusWeeks(1);
                break;
            case "month":
            case "1month":
                end = today.plusMonths(1);
                break;
            default:
                throw new RuntimeException("Invalid period. Use: day, week, month");
        }

        if (user.getSubscriptions().isEmpty()) {
            return List.of();
        }

        return weatherForecastRepository.findByCityInAndDateBetween(
                user.getSubscriptions(),
                today,
                end
        );
    }
}