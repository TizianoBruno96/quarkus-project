package org.acme.service.implementation;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.NotFoundException;
import org.acme.entity.Car;
import org.acme.entity.Driver;
import org.acme.entity.dto.request.CarDTORequest;
import org.acme.entity.dto.response.CarDTOResponse;
import org.acme.entity.forms.CarConnectForm;
import org.acme.repository.CarRepository;
import org.acme.repository.DriverRepository;
import org.acme.service.interfaces.ICarService;
import org.acme.service.utils.CarMapper;

import java.util.List;

/**
 * Implementation of the {@link ICarService} interface providing CRUD operations for cars.
 */
@ApplicationScoped
public class CarServiceImpl implements ICarService {

    private final CarRepository carRepository;
    private final DriverRepository driverRepository;

    @Inject
    public CarServiceImpl(CarRepository carRepository, DriverRepository driverRepository) {
        this.carRepository = carRepository;
        this.driverRepository = driverRepository;
    }

    /**
     * Saves a new car based on the provided request.
     * Connects the specified driver to the car if specified in the request.
     *
     * @param request The request containing car information.
     * @throws RuntimeException If the car with the provided plate already exists.
     */
    @Override
    @Transactional
    public void save(CarDTORequest request) throws RuntimeException {
        // Map the request to a Car entity
        Car car = CarMapper.requestMapper(request);

        // Check if the car already exists
        if (carRepository.existsByPlate(request.getPlate())) {
            throw new RuntimeException("L'auto è già stata inserita, usare il comando UPDATE: " + request.getPlate());
        }

        // Connect the driver if specified in the request
        if (request.getEmailDriver() != null) {
            Driver driver = driverRepository.findByEmail(request.getEmailDriver());
            car.setDriver(driver);
        }

        // Persist the car
        carRepository.persist(car);
    }

    /**
     * Updates an existing car based on the provided request.
     *
     * @param request The request containing updated car information.
     * @throws NotFoundException If the car with the provided plate does not exist.
     */
    @Override
    @Transactional
    public void update(CarDTORequest request) throws NotFoundException {
        Car car = carRepository.findByPlate(request.getPlate());

        if (!carRepository.existsByPlate(request.getPlate())) {
            throw new NotFoundException("L'auto non esiste, usare il comando SAVE: " + request.getPlate());
        }

        car.setBrand(request.getBrand());
        car.setName(request.getName());
        car.setFuelCap(request.getFuelCap());
        car.setWheelsNum(request.getWheelsNum());

        if (request.getEmailDriver() != null) {
            Driver driver = driverRepository.findByEmail(request.getEmailDriver());
            car.setDriver(driver);
        }
    }

    /**
     * Deletes a car by its ID.
     *
     * @param id The ID of the car to delete.
     * @return True if the car was successfully deleted, false otherwise.
     */
    @Override
    @Transactional
    public boolean delete(long id) {
        return carRepository.deleteById(id);
    }

    /**
     * Deletes a car by its plate number.
     *
     * @param plate The plate number of the car to delete.
     * @return True if the car was successfully deleted, false otherwise.
     */
    @Override
    @Transactional
    public boolean delete(String plate) {
        return carRepository.deleteByPlate(plate);
    }

    /**
     * Finds and returns a DTO response for a car by its ID.
     *
     * @param id The ID of the car to find.
     * @return The DTO response for the found car.
     * @throws NotFoundException If the car with the specified ID is not found.
     */
    @Override
    public CarDTOResponse find(long id) {
        CarDTOResponse dtoResponse;
        Car car = carRepository.findById(id);

        if (car == null) {
            throw new NotFoundException("Auto non trovata");
        }

        dtoResponse = CarMapper.responseMapper(car);
        return dtoResponse;
    }

    /**
     * Finds and returns a DTO response for a car by its plate number.
     *
     * @param plate The plate number of the car to find.
     * @return The DTO response for the found car.
     * @throws NotFoundException If the car with the specified plate number is not found.
     */
    @Override
    public CarDTOResponse find(String plate) {
        CarDTOResponse dtoResponse;
        Car car = carRepository.find("plate", plate).firstResult();

        if (car == null) {
            throw new NotFoundException("Auto non trovata");
        }

        dtoResponse = CarMapper.responseMapper(car);
        return dtoResponse;
    }

    /**
     * Retrieves and returns DTO responses for all cars in the database.
     *
     * @return List of DTO responses for all cars.
     * @throws NotFoundException If there are no cars in the database.
     */
    @Override
    public List<CarDTOResponse> selectAllCar() {
        List<Car> cars = carRepository.listAll();

        if (cars.isEmpty()) {
            throw new NotFoundException("Non esistono auto");
        }

        return CarMapper.responseMapper(cars);
    }

    /**
     * Connects a driver to multiple cars based on the provided connection form.
     *
     * @param connectForm The form containing the plates of cars to connect and the email of the driver.
     * @throws RuntimeException If there is an error during the connection process.
     */
    @Override
    @Transactional
    public void connectToDriver(CarConnectForm connectForm) throws RuntimeException {
        List<String> plates = connectForm.getPlates();
        String email = connectForm.getEmail();

        if (plates.isEmpty() || email.isBlank()) {
            throw new RuntimeException("Errore durante il salvataggio");
        }

        for (String plate : plates) {
            if (!carRepository.existsByPlate(plate)) continue;

            Car car = carRepository.findByPlate(plate);
            Driver driver = driverRepository.findByEmail(email);

            car.setDriver(driver);
        }
    }

    /**
     * Removes the driver from multiple cars based on the provided list of plates.
     *
     * @param plates The list of plates of cars from which to remove the driver.
     */
    @Override
    @Transactional
    public void removeDriver(List<String> plates) {
        for (String plate : plates) {
            Car car = carRepository.findByPlate(plate);
            if (car.getDriver() == null) continue;

            car.setDriver(null);
            carRepository.persist(car);
        }
    }

    /**
     * Checks if a car with the specified ID exists.
     *
     * @param id The ID of the car to check.
     * @return True if the car exists, false otherwise.
     */
    @Override
    public boolean exists(long id) {
        return carRepository.findById(id) != null;
    }

    /**
     * Checks if a car with the specified plate number exists.
     *
     * @param plate The plate number of the car to check.
     * @return True if the car exists, false otherwise.
     */
    @Override
    public boolean exists(String plate) {
        return carRepository.existsByPlate(plate);
    }

    /**
     * Returns the count of cars in the database.
     *
     * @return The count of cars.
     */
    @Override
    public long count() {
        return carRepository.count();
    }

    /**
     * Searches for cars based on the provided request and returns DTO responses.
     *
     * @param request The request containing search parameters.
     * @return List of DTO responses for the found cars.
     * @throws NotFoundException If there are no cars found with the specified parameters.
     */
    @Override
    public List<CarDTOResponse> searchQuery(CarDTORequest request) {
        List<Car> cars = carRepository.searchQuery(request);

        if (cars.isEmpty()) {
            throw new NotFoundException("Non esistono auto con i parametri richiesti");
        }

        return CarMapper.responseMapper(cars);
    }
}