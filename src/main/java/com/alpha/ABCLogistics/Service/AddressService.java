package com.alpha.ABCLogistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Entity.Address;
import com.alpha.ABCLogistics.Exception.AddressAlreadyPresentException;
import com.alpha.ABCLogistics.Exception.AddressNotFoundException;
import com.alpha.ABCLogistics.Repository.AddressRepository;
@Service
public class AddressService {
	@Autowired
	AddressRepository addressRepository;

	public ResponseEntity<ResponseStructure<Address>> saveAddress(Address address) {
		// TODO Auto-generated method stub
		Optional<Address> addOptional = addressRepository.findById(address.getId());
		if(addOptional.isPresent()) {
			throw new AddressAlreadyPresentException();
		}
		
		Address saveAddress = addressRepository.save(address);
		ResponseStructure<Address> responseStructure = new ResponseStructure<Address>();
		responseStructure.setData(saveAddress);
		responseStructure.setMessage("Address Saved");
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.CREATED);
	}
	
	public ResponseEntity<ResponseStructure<Address>> findaddressById(int id) {
		// TODO Auto-generated method stub
		Optional<Address> addressOptional = addressRepository.findById(id);
		if(!addressOptional.isPresent()) {
			throw new AddressNotFoundException();		
	}
		ResponseStructure<Address> responseStructure= new ResponseStructure<Address>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Address with id"+id+"found");
		responseStructure.setData(addressOptional.get());
		
		return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.FOUND);
	}
	

	public ResponseEntity<ResponseStructure<Address>> deleteaddress(int id) {
		// TODO Auto-generated method stub
		Optional<Address> addressOptional = addressRepository.findById(id);
		if(!addressOptional.isPresent()) {
			throw new AddressNotFoundException();		
	}
		addressRepository.deleteById(id);
		ResponseStructure<Address> responseStructure= new ResponseStructure<Address>();
		responseStructure.setStatuscode(HttpStatus.OK.value());
		responseStructure.setMessage("Address with id"+id+"deleted");
		responseStructure.setData(addressOptional.get());
		
		return new ResponseEntity<ResponseStructure<Address>>(responseStructure,HttpStatus.OK);
  }
	
}
