package org.acme.service.implementation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.acme.entity.Car;
import org.acme.entity.City;
import org.acme.entity.Driver;
import org.acme.entity.dto.request.DriverDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;
import org.acme.entity.dto.response.CityDTOResponse;
import org.acme.entity.dto.response.DriverDTOResponse;
import org.acme.repository.CarRepository;
import org.acme.repository.CityRepository;
import org.acme.repository.DriverRepository;
import org.acme.service.interfaces.ICityService;
import org.acme.service.interfaces.IDriverService;
import org.acme.service.utils.CarMapper;
import org.acme.service.utils.CityMapper;
import org.acme.service.utils.DriverMapper;

import java.util.List;

/**
 * Implementation of the {@link IDriverService} interface providing CRUD operations for drivers.
 */
@ApplicationScoped
public class DriverServiceImpl implements IDriverService {

    private final DriverRepository driverRepository;
    private final CityRepository cityRepository;
    private final CarRepository carRepository;

    @Inject
    public DriverServiceImpl(DriverRepository driverRepository, CityRepository cityRepository, CarRepository carRepository) {
        this.driverRepository = driverRepository;
        this.cityRepository = cityRepository;
        this.carRepository = carRepository;
    }

    /**
     * Saves a new driver based on the provided request. Connects the driver to the specified cars and cities.
     *
     * @param request The request containing information about the driver.
     */
    @Override
    @Transactional
    public void save(DriverDTORequest request) {
        Driver driver;
        driver = DriverMapper.requestMapper(request);

        if (driverRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Il driver è già stato inserito, usare il comando UPDATE: " + request.getEmail());
        }

        for (String plate : request.getPlates()) {
            Car car = carRepository.findByPlate(plate);
            if (car != null) {
                driver.getCars().add(car);

                car.setDriver(driver);
            }
        }

        for (String cap : request.getCaps()) {
            City city = cityRepository.findByCap(cap);
            if (city != null) {
                driver.getCities().add(city);

                city.getDrivers().add(driver);
            }
        }

        driverRepository.persist(driver);
    }

    /**
     * Updates an existing driver based on the provided request. Also updates the association with cars and cities.
     *
     * @param request The request containing updated information about the driver.
     */
    @Override
    @Transactional
    public void update(DriverDTORequest request) {
        Driver driver = driverRepository.findByEmail(request.getEmail());

        if (!driverRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Il driver non esiste, usare il comando SAVE: " + request.getEmail());
        }

        driver.setName(request.getName());
        driver.setSurname(request.getSurname());

        for (String plate : request.getPlates()) {
            Car car = carRepository.findByPlate(plate);
            if (car != null) {
                driver.getCars().add(car);
            }
        }

        for (String cap : request.getCaps()) {
            City city = cityRepository.findByCap(cap);
            if (city != null) {
                driver.getCities().add(city);
            }
        }
    }

    /**
     * Deletes a driver based on their ID.
     *
     * @param id The ID of the driver to delete.
     * @return True if the driver is successfully deleted, otherwise false.
     */
    @Override
    @Transactional
    public boolean delete(long id) {
        return driverRepository.deleteById(id);
    }

    /**
     * Deletes a driver based on their email.
     *
     * @param email The email of the driver to delete.
     * @return True if the driver is successfully deleted, otherwise false.
     */
    @Override
    @Transactional
    public boolean delete(String email) {
        return driverRepository.deleteByEmail(email);
    }

    /**
     * Finds and returns a DTO response for a driver based on their ID. Includes information about associated cars and cities.
     *
     * @param id The ID of the driver to find.
     * @return The DTO response for the found driver.
     * @throws NotFoundException If the driver with the specified ID is not found.
     */
    @Override
    public DriverDTOResponse find(long id) {
        DriverDTOResponse dtoResponse;
        Driver driver = driverRepository.findById(id);

        if (driver == null) {
            throw new NotFoundException("Driver non trovato");
        }

        dtoResponse = DriverMapper.responseMapper(driver);

        for (Car car : driver.getCars()) {
            CarDTOResponse carDTOResponse = CarMapper.responseMapper(car);
            dtoResponse.getCars().add(carDTOResponse);
        }

        for (City city : driver.getCities()) {
            CityDTOResponse cityDTOResponse = CityMapper.responseMapper(city);
            dtoResponse.getCities().add(cityDTOResponse);
        }

        return dtoResponse;
    }

    /**
     * Finds and returns a DTO response for a driver based on their email. Includes information about associated cars and cities.
     *
     * @param email The email of the driver to find.
     * @return The DTO response for the found driver.
     * @throws NotFoundException If the driver with the specified email is not found.
     */
    @Override
    public DriverDTOResponse find(String email) {
        DriverDTOResponse dtoResponse;
        Driver driver = driverRepository.findByEmail(email);

        if (driver == null) {
            throw new NotFoundException("Driver non trovato");
        }

        dtoResponse = DriverMapper.responseMapper(driver);

        for (Car car : driver.getCars()) {
            CarDTOResponse carDTOResponse = CarMapper.responseMapper(car);
            dtoResponse.getCars().add(carDTOResponse);
        }

        for (City city : driver.getCities()) {
            CityDTOResponse cityDTOResponse = CityMapper.responseMapper(city);
            dtoResponse.getCities().add(cityDTOResponse);
        }

        return dtoResponse;
    }

    /**
     * Returns a list of DTO responses for all drivers in the system.
     *
     * @return The list of DTO responses for all drivers.
     * @throws NotFoundException If there are no drivers in the system.
     */
    @Override
    public List<DriverDTOResponse> selectAll() {
        List<Driver> drivers = driverRepository.listAll();

        if (drivers.isEmpty()) {
            throw new NotFoundException("Non esistono drivers");
        }

        return DriverMapper.responseMapper(drivers);
    }

    /**
     * Checks the existence of a driver based on their ID.
     *
     * @param id The ID of the driver to check.
     * @return True if the driver exists, otherwise false.
     */
    @Override
    public boolean exists(long id) {
        return driverRepository.findById(id) != null;
    }

    /**
     * Checks the existence of a driver based on their email.
     *
     * @param email The email of the driver to check.
     * @return True if the driver exists, otherwise false.
     */
    @Override
    public boolean exists(String email) {
        return driverRepository.existsByEmail(email);
    }

    /**
     * Returns the total number of drivers in the system.
     *
     * @return The total number of drivers.
     */
    @Override
    public long count() {
        return driverRepository.count();
    }

    /**
     * Performs a search for drivers based on the specified criteria in the request.
     *
     * @param request The request containing search criteria.
     * @return The list of drivers that match the search criteria.
     * @throws NotFoundException If there are no drivers that match the search criteria.
     */
    @Override
    public List<DriverDTOResponse> searchQuery(DriverDTORequest request) {
        List<Driver> drivers = driverRepository.searchQuery(request);

        if (drivers.isEmpty()) {
            throw new NotFoundException("Non esistono drivers con i parametri richiesti");
        }

        return DriverMapper.responseMapper(drivers);
    }
}