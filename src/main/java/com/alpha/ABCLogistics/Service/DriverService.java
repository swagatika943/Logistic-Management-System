package com.alpha.ABCLogistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.alpha.ABCLogistics.Dto.DriverDto;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Entity.Carrier;
import com.alpha.ABCLogistics.Entity.Driver;
import com.alpha.ABCLogistics.Entity.Truck;
import com.alpha.ABCLogistics.Exception.CarrierNotFoundException;
import com.alpha.ABCLogistics.Exception.DriverAlreadyPresentException;
import com.alpha.ABCLogistics.Exception.DriverNotFoundException;
import com.alpha.ABCLogistics.Exception.TruckNotFoundException;
import com.alpha.ABCLogistics.Repository.CarrierRepository;
import com.alpha.ABCLogistics.Repository.DriverRepository;
import com.alpha.ABCLogistics.Repository.TruckRepository;
@Service
public class DriverService {
	@Autowired
	DriverRepository driverRepository;
	
	@Autowired
	TruckRepository truckRepository;
	
	@Autowired
	CarrierRepository carrierRepository;
	
	
	public ResponseEntity<ResponseStructure<Driver>> saveDriver(DriverDto driverDto) {
		// TODO Auto-generated method stub
		Driver driver = new Driver();
		driver.setId(driverDto.getId());
		driver.setName(driverDto.getName());
		driver.setContact(driverDto.getContact());
		
		   Optional<Driver> driverOptional = driverRepository.findById(driverDto.getId());
		   if(driverOptional.isPresent()) {
			  throw new DriverAlreadyPresentException();
		}
			Driver saveDriver = driverRepository.save(driver);
			ResponseStructure<Driver> responseStructure = new ResponseStructure<Driver>();
			responseStructure.setData(saveDriver);
			responseStructure.setMessage("Driver Saved");
			responseStructure.setStatuscode(HttpStatus.CREATED.value());
			return new ResponseEntity<ResponseStructure<Driver>>(HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Driver>> finddriverById(int id) {
		// TODO Auto-generated method stub
		Optional<Driver> driverOptional = driverRepository.findById(id);
		if(!driverOptional.isPresent()) {
			throw new DriverNotFoundException();		
	}
		ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Driver with id"+id+"found");
		responseStructure.setData(driverOptional.get());
		
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.FOUND);
	}
	
	public ResponseEntity<ResponseStructure<Driver>> deletedriver(int id) {
		// TODO Auto-generated method stub
		Optional<Driver> driverOptional = driverRepository.findById(id);
		if(!driverOptional.isPresent()) {
			throw new DriverNotFoundException();		
	}
		driverRepository.deleteById(id);
		ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Driver with id"+id+"deleted");
		responseStructure.setData(driverOptional.get());
		
		return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.OK);
  }
	

//    public ResponseEntity<ResponseStructure<Driver>> updatedriver(int carrierid, int truckid, int driverid) {
//	
//	    Optional<Driver> driverOptional = driverRepository.findById(driverid);
//	      if(!driverOptional.isPresent()) {
//		    throw new DriverAlreadyPresentException();
//	  }
//	
//	   Optional<Truck> truckOptional = truckRepository.findById(truckid);
//	     if(!truckOptional.isPresent()) {
//		   throw new TruckNotFoundException();
//		
//	}
//	Optional<Carrier> carrierOptional = carrierRepository.findById(carrierid);
//	if(!carrierOptional.isPresent()) {
//		throw new CarrierNotFoundException();
//	}
//           Driver d = driverOptional.get();
//             Carrier c = carrierOptional.get();
//             Truck t = truckOptional.get();
//             d.setTruck(t);
//             d.setCarrier(c);	
//             driverRepository.save(d);
//
//             ResponseStructure<Driver> responseStructure= new ResponseStructure<Driver>();
//             responseStructure.setStatuscode(HttpStatus.OK.value());
//             responseStructure.setMessage("Driver with id found");
//             responseStructure.setData(d);
//             return new ResponseEntity<ResponseStructure<Driver>>(responseStructure,HttpStatus.ACCEPTED);
//    }
	
      public ResponseEntity<ResponseStructure<Driver>> updatedriver(int driverid, int carrierid, int truckid) {
		
		Driver founddriver=driverRepository.findById(driverid).orElseThrow(()->new DriverNotFoundException());
		Truck foundtruck=truckRepository.findById(truckid).orElseThrow(()->new  TruckNotFoundException());
		Carrier foundcarrier=carrierRepository.findById(carrierid).orElseThrow(()->new CarrierNotFoundException());
		
		founddriver.setTruck(foundtruck);
		founddriver.setCarrier(foundcarrier);
		foundtruck.setStatus("inuse");
		foundtruck.setCarrier(foundcarrier);
		truckRepository.save(foundtruck);
			
		Driver saveddriver=driverRepository.save(founddriver);
		ResponseStructure<Driver> rs=new ResponseStructure<Driver>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Driver Updated");
		rs.setData(saveddriver);
		return new ResponseEntity<ResponseStructure<Driver>>(rs,HttpStatus.OK);
	
	}
}


