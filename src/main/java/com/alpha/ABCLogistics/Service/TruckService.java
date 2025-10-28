package com.alpha.ABCLogistics.Service;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Dto.TruckDto;
import com.alpha.ABCLogistics.Entity.Truck;
import com.alpha.ABCLogistics.Exception.TruckAlreadyPresentException;
import com.alpha.ABCLogistics.Exception.TruckNotFoundException;
import com.alpha.ABCLogistics.Repository.TruckRepository;

@Service
public class TruckService {
	
	@Autowired
	TruckRepository truckRepository;
	public ResponseEntity<ResponseStructure<Truck>>  saveTruck(TruckDto truckDto) {
		Truck truck = new Truck();
		truck.setId(truckDto.getId());
		truck.setName(truckDto.getName());
		truck.setNumber(truckDto.getNumber());
		truck.setCapacity(truckDto.getCapacity());
		truck.setStatus(truckDto.getStatus());
		
		
		   Optional<Truck> truckOptional = truckRepository.findById(truckDto.getId());
		   if(truckOptional.isPresent()) {
			  throw new TruckAlreadyPresentException();
		}
			Truck saveTruck = truckRepository.save(truck);
			ResponseStructure<Truck> responseStructure = new ResponseStructure<Truck>();
			responseStructure.setData(saveTruck);
			responseStructure.setMessage("Truck Saved");
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.CREATED);
		}

	   public ResponseEntity<ResponseStructure<Truck>> findtruckById(int id) {
		// TODO Auto-generated method stub
		Optional<Truck> truckOptional = truckRepository.findById(id);
		if(!truckOptional.isPresent()) {
			throw new TruckNotFoundException();		
	}
		ResponseStructure<Truck> responseStructure= new ResponseStructure<Truck>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Truck with id"+id+"found");
		responseStructure.setData(truckOptional.get());
		
		return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Truck>> deletetruck(int id) {
		// TODO Auto-generated method stub
		Optional<Truck> truckOptional = truckRepository.findById(id);
		if(!truckOptional.isPresent()) {
			throw new TruckNotFoundException();		
	}
		truckRepository.deleteById(id);
		ResponseStructure<Truck> responseStructure= new ResponseStructure<Truck>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Truck with id"+id+"deleted");
		responseStructure.setData(truckOptional.get());
		
		return new ResponseEntity<ResponseStructure<Truck>>(responseStructure,HttpStatus.OK);
  }
}

