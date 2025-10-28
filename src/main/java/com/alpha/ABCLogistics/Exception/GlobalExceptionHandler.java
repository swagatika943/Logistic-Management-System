package com.alpha.ABCLogistics.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.ABCLogistics.Dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
	@ExceptionHandler(AddressAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> AddressIsAlreadyPresentException(AddressAlreadyPresentException ex) {

		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Address is Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(AddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> AddressNotFoundException(AddressNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Address is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	@ExceptionHandler(CarrierAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> CarriersAlreadyPresentException(CarrierAlreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Carrier is Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(CarrierNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> CarrierNotFoundException(CarrierNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Carrier is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	@ExceptionHandler(DriverAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> DriverAlreadyPresentException(DriverAlreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Driver is Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(DriverNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> DriverNotFoundException(DriverNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Driver is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	@ExceptionHandler(TruckAlreadyPresentException.class)
	public ResponseEntity<ResponseStructure<String>> TruckAlreadyPresentException(TruckAlreadyPresentException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.ALREADY_REPORTED.value());
		resStructure.setMessage("Truck is Already Present");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.ALREADY_REPORTED);
	}
	@ExceptionHandler(TruckNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> TruckNotFoundException(TruckNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Truck is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	
	@ExceptionHandler(LoadingAddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> LoadingAddressNotFoundException(LoadingAddressNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Address is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	@ExceptionHandler(UnloadingAddressNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> UnloadingAddressNotFoundException(UnloadingAddressNotFoundException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_FOUND.value());
		resStructure.setMessage("Address is not found");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_FOUND);
   }
	
	@ExceptionHandler(SameAdressNotPosibleException.class)
	public ResponseEntity<ResponseStructure<String>> SameAddressNotPossibleException(SameAdressNotPosibleException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_ACCEPTABLE.value());
		resStructure.setMessage("SameAddressNotPossibleException");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_ACCEPTABLE);
		
	}
	
	@ExceptionHandler(OrderAlreadyCancleException.class)
	public ResponseEntity<ResponseStructure<String>> OrderAlreadyCancleException(OrderAlreadyCancleException ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.NOT_ACCEPTABLE.value());
		resStructure.setMessage("OrderAlreadyCancleException");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.NOT_ACCEPTABLE);
		
	}
	
	@ExceptionHandler(CarrierNotAssingedToTheOrder.class)
	public ResponseEntity<ResponseStructure<String>> CarrierNotAssingedToTheOrder(CarrierNotAssingedToTheOrder ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.CREATED.value());
		resStructure.setMessage("CarrierNotAssingedToTheOrder");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.CREATED);
		
	}
	
	@ExceptionHandler(LoadingIsNotAssignedToOrder.class)
	public ResponseEntity<ResponseStructure<String>> LoadingIsNotAssignedToOrder(LoadingIsNotAssignedToOrder ex) {
		
		ResponseStructure<String> resStructure = new ResponseStructure<String>();
		resStructure.setStatuscode(HttpStatus.CREATED.value());
		resStructure.setMessage("LoadingIsNotAssignedToOrder");
		resStructure.setData(null);
		return new ResponseEntity<ResponseStructure<String>>(resStructure,HttpStatus.CREATED);
		
	}
	
}
