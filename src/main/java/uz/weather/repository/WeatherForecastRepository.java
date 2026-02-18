package uz.weather.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import uz.weather.domain.City;
import uz.weather.domain.WeatherForecast;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

public interface WeatherForecastRepository extends JpaRepository<WeatherForecast, Long> {

    List<WeatherForecast> findByCityInAndDateBetween(
            Collection<City> cities,
            LocalDate start,
            LocalDate end
    );
}