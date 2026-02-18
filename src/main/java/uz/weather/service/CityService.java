package uz.weather.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import uz.weather.domain.City;
import uz.weather.dto.CityRequest;
import uz.weather.repository.CityRepository;

import java.util.List;

@Service
@Transactional
public class CityService {

    private final CityRepository cityRepository;

    public CityService(CityRepository cityRepository) {
        this.cityRepository = cityRepository;
    }

    public List<City> findAll() {
        return cityRepository.findAll();
    }

    public City getById(Long id) {
        return cityRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("City not found"));
    }

    public City create(CityRequest request) {
        City city = new City();
        city.setName(request.getName());
        city.setCountry(request.getCountry());
        return cityRepository.save(city);
    }

    public City update(Long id, CityRequest request) {
        City city = getById(id);
        city.setName(request.getName());
        city.setCountry(request.getCountry());
        return cityRepository.save(city);
    }
}
