import { CarDTOResponse } from "./car-dtoresponse";
import { CityDTOResponse } from "./city-dtoresponse";

export interface DriverDTOResponse {
    name: string;
    surname: string;
    email: string;
    cars: CarDTOResponse[];
    cities: CityDTOResponse[];
}
