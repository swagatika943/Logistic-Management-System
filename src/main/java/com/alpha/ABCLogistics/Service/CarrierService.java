package com.alpha.ABCLogistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Entity.Carrier;
import com.alpha.ABCLogistics.Exception.CarrierAlreadyPresentException;
import com.alpha.ABCLogistics.Exception.CarrierNotFoundException;
import com.alpha.ABCLogistics.Repository.CarrierRepository;

@Service
public class CarrierService {
	
	@Autowired 
	CarrierRepository carrierRepository;

	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(Carrier carrier) {
		// TODO Auto-generated method stub
		Optional<Carrier> carrierOptional = carrierRepository.findById(carrier.getId());
		if(carrierOptional.isPresent()) {
			throw new CarrierAlreadyPresentException();
		}
		Carrier saveCarrier = carrierRepository.save(carrier);
		ResponseStructure<Carrier> responseStructure = new ResponseStructure<Carrier>();
		responseStructure.setData(saveCarrier);
		responseStructure.setMessage("Carrier Saved");
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.CREATED);
		
	}

	public ResponseEntity<ResponseStructure<Carrier>> findcarrierById(int id) {
		// TODO Auto-generated method stub
				Optional<Carrier> carrierOptional = carrierRepository.findById(id);
				if(!carrierOptional.isPresent()) {
					throw new CarrierNotFoundException();		
			}
				ResponseStructure<Carrier> responseStructure= new ResponseStructure<Carrier>();
				responseStructure.setStatuscode(HttpStatus.OK.value());
				responseStructure.setMessage("Carrier with id"+id+"found");
				responseStructure.setData(carrierOptional.get());
				
				return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.FOUND);
	}

	public ResponseEntity<ResponseStructure<Carrier>> deletecarrier(int id) {
		// TODO Auto-generated method stub
		Optional<Carrier> carrierOptional = carrierRepository.findById(id);
		if(!carrierOptional.isPresent()) {
			throw new CarrierNotFoundException();		
	}
		carrierRepository.deleteById(id);
		ResponseStructure<Carrier> responseStructure= new ResponseStructure<Carrier>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Carrier with id"+id+"deleted");
		responseStructure.setData(carrierOptional.get());
		
		return new ResponseEntity<ResponseStructure<Carrier>>(responseStructure,HttpStatus.OK);
		
	}

}
