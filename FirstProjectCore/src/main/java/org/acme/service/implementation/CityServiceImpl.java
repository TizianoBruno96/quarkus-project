package org.acme.service.implementation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.acme.entity.City;
import org.acme.entity.Driver;
import org.acme.entity.dto.request.CityDTORequest;
import org.acme.entity.dto.response.CityDTOResponse;
import org.acme.entity.forms.CityConnectForm;
import org.acme.repository.CityRepository;
import org.acme.repository.DriverRepository;
import org.acme.service.interfaces.ICityService;
import org.acme.service.utils.CityMapper;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementation of the {@link ICityService} interface providing CRUD operations for cities.
 */
@ApplicationScoped
public class CityServiceImpl implements ICityService {

    private final CityRepository cityRepository;
    private final DriverRepository driverRepository;

    @Inject
    public CityServiceImpl(CityRepository cityRepository, DriverRepository driverRepository) {
        this.cityRepository = cityRepository;
        this.driverRepository = driverRepository;
    }

    /**
     * Saves a new city based on the provided request.
     * Connects all specified drivers to the city.
     *
     * @param request The request containing city information.
     * @throws RuntimeException If the city with the provided CAP already exists.
     */
    @Override
    @Transactional
    public void save(CityDTORequest request) {
        City city;
        city = CityMapper.requestMapper(request);

        if (cityRepository.existsbyCap(request.getCap())) {
            throw new RuntimeException("La città è già stata inserita, usare il comando UPDATE: " + request.getCap());
        }

        cityRepository.persist(city);

        // Connect all drivers to the city
        if(!request.getDriversEmails().isEmpty()) {
            List<String> caps = new ArrayList<>();
            caps.add(request.getCap());
            CityConnectForm connectForm = new CityConnectForm(request.getDriversEmails(), caps);
            connectToDriver(connectForm);
        }
    }

    /**
     * Updates an existing city based on the provided request.
     *
     * @param request The request containing updated city information.
     * @throws NotFoundException If the city with the provided CAP does not exist.
     */
    @Override
    @Transactional
    public void update(CityDTORequest request) {
        City city = cityRepository.findByCap(request.getCap());

        if (!cityRepository.existsbyCap(request.getCap())) {
            throw new NotFoundException("La città non esiste, usare il comando SAVE: " + request.getCap());
        }

        city.setName(request.getName());
        city.setPopulation(request.getPopulation());
        city.setPresidentName(request.getPresidentName());
    }

    /**
     * Deletes a city by its ID.
     *
     * @param id The ID of the city to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    @Override
    @Transactional
    public boolean delete(long id) {
        return cityRepository.deleteById(id);
    }

    /**
     * Deletes a city by its CAP (postal code).
     *
     * @param cap The CAP of the city to delete.
     * @return True if the deletion is successful, false otherwise.
     */
    @Override
    @Transactional
    public boolean delete(String cap) {
        return cityRepository.deleteByCap(cap);
    }

    /**
     * Finds a city by its ID and returns a DTO response.
     *
     * @param id The ID of the city to find.
     * @return The DTO response for the found city.
     * @throws NotFoundException If the city with the provided ID is not found.
     */
    @Override
    public CityDTOResponse find(long id) {
        CityDTOResponse dtoResponse;
        City city = cityRepository.findById(id);

        if (city == null) {
            throw new NotFoundException("Città non trovata");
        }

        dtoResponse = CityMapper.responseMapper(city);
        return dtoResponse;
    }

    /**
     * Finds a city by its CAP (postal code) and returns a DTO response.
     *
     * @param cap The CAP of the city to find.
     * @return The DTO response for the found city.
     * @throws NotFoundException If the city with the provided CAP is not found.
     */
    @Override
    public CityDTOResponse find(String cap) {
        CityDTOResponse dtoResponse;
        City city = cityRepository.findByCap(cap);

        if (city == null) {
            throw new NotFoundException("Città non trovata");
        }

        dtoResponse = CityMapper.responseMapper(city);
        return dtoResponse;
    }

    /**
     * Retrieves a list of all cities and returns DTO responses.
     *
     * @return List of DTO responses for all cities.
     * @throws NotFoundException If there are no cities found.
     */
    @Override
    public List<CityDTOResponse> selectAllCities() {
        List<City> cities = cityRepository.listAll();

        if (cities.isEmpty()) {
            throw new NotFoundException("Non ci sono città");
        }

        return CityMapper.responseMapper(cities);
    }

    /**
     * Connects specified drivers to the specified cities.
     *
     * @param connectForm The form containing CAPs and emails for connection.
     * @return True if the connection is successful, false otherwise.
     * @throws RuntimeException If there is an error during the connection process.
     */
    @Override
    @Transactional
    public boolean connectToDriver(CityConnectForm connectForm) throws RuntimeException {
        List<City> cities = new ArrayList<>();
        List<Driver> drivers = new ArrayList<>();

        // Check that the two lists are not empty
        if (connectForm.getCaps().isEmpty()) {
            throw new RuntimeException("Nessuna città rilevata");
        }
        if (connectForm.getEmails().isEmpty()) {
            throw new RuntimeException("Nessun driver rilevato");
        }

        // Populate the array of cities
        for (String cap : connectForm.getCaps()) {
            City city = cityRepository.findByCap(cap);
            cities.add(city);
        }

        // Populate the array of drivers
        for (String email : connectForm.getEmails()) {
            Driver driver = driverRepository.findByEmail(email);
            drivers.add(driver);
        }

        // Check that cities and drivers have been found
        if (cities.isEmpty() || drivers.isEmpty()) return false;

        for (City city : cities) {
            for (Driver driver : drivers) {
                city.getDrivers().add(driver);
            }
            cityRepository.persist(city);
        }

        return true;
    }

    /**
     * Removes specified drivers from the specified cities.
     *
     * @param connectForm The form containing CAPs and emails for removal.
     * @return True if the removal is successful, false otherwise.
     * @throws RuntimeException If there is an error during the removal process.
     */
    @Override
    @Transactional
    public boolean removeToDriver(CityConnectForm connectForm) throws RuntimeException {
        List<City> cities = new ArrayList<>();
        List<Driver> drivers = new ArrayList<>();

        // Check that the two lists are not empty
        if (connectForm.getCaps().isEmpty() || connectForm.getEmails().isEmpty()) {
            throw new RuntimeException("Errore durante la rimozione");
        }

        // Populate the array of cities
        for (String cap : connectForm.getCaps()) {
            City city = cityRepository.findByCap(cap);
            cities.add(city);
        }

        // Populate the array of drivers
        for (String email : connectForm.getEmails()) {
            Driver driver = driverRepository.findByEmail(email);
            drivers.add(driver);
        }

        // Check that cities and drivers have been found
        if (cities.isEmpty() || drivers.isEmpty()) return false;

        for (City city : cities) {
            for (Driver driver : drivers) {
                // If the city does not already contain the driver, then move to the next iteration
                if (!city.getDrivers().contains(driver)) continue;
                city.getDrivers().remove(driver);
            }
            cityRepository.persist(city);
        }

        return true;
    }

    /**
     * Checks if a city with the specified ID exists.
     *
     * @param id The ID of the city to check.
     * @return True if the city exists, false otherwise.
     */
    @Override
    public boolean exists(long id) {
        return cityRepository.findById(id) != null;
    }

    /**
     * Checks if a city with the specified CAP (postal code) exists.
     *
     * @param cap The CAP of the city to check.
     * @return True if the city exists, false otherwise.
     */
    @Override
    public boolean exists(String cap) {
        return cityRepository.existsbyCap(cap);
    }

    /**
     * Returns the count of cities in the database.
     *
     * @return The count of cities.
     */
    @Override
    public long count() {
        return cityRepository.count();
    }

    /**
     * Searches for cities based on the provided request and returns DTO responses.
     *
     * @param request The request containing search parameters.
     * @return List of DTO responses for the found cities.
     * @throws NotFoundException If there are no cities found with the specified parameters.
     */
    @Override
    public List<CityDTOResponse> searchQuery(CityDTORequest request) {
        List<City> cities = cityRepository.searchQuery(request);

        if (cities.isEmpty()) {
            throw new NotFoundException("Non ci sono città con i parametri richiesti");
        }

        return CityMapper.responseMapper(cities);
    }
}