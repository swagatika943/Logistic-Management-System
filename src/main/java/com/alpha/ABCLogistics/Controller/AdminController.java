package com.alpha.ABCLogistics.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.alpha.ABCLogistics.Dto.DriverDto;
import com.alpha.ABCLogistics.Dto.LoadingDto;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Dto.TruckDto;
import com.alpha.ABCLogistics.Dto.UnLoadingDto;
import com.alpha.ABCLogistics.Entity.Address;
import com.alpha.ABCLogistics.Entity.Carrier;
import com.alpha.ABCLogistics.Entity.Driver;
import com.alpha.ABCLogistics.Entity.Order;
import com.alpha.ABCLogistics.Entity.Truck;
import com.alpha.ABCLogistics.Service.AddressService;
import com.alpha.ABCLogistics.Service.CarrierService;
import com.alpha.ABCLogistics.Service.DriverService;
import com.alpha.ABCLogistics.Service.OrderService;
import com.alpha.ABCLogistics.Service.TruckService;

@RestController
@RequestMapping("/admin")
public class AdminController {
	@Autowired
	AddressService addressService;
	
	@Autowired
	TruckService truckService;
	
	@Autowired
	CarrierService carrierService;
	
	@Autowired
	DriverService driverService;
	
	@Autowired
	OrderService orderService;
	
	
	@PostMapping("/saveaddress")
	public ResponseEntity<ResponseStructure<Address>> saveAddress(@RequestBody Address address) {
		return addressService.saveAddress(address);
	}
	@PostMapping("/findAddressById/{id}")
	public ResponseEntity<ResponseStructure<Address>> findDocById(@PathVariable int id) {
		return addressService.findaddressById(id);
	}
	@PostMapping("/deleteAdreesByid/{id}")
	public ResponseEntity<ResponseStructure<Address>> deleteaddressByid(@PathVariable int id) {
		return addressService.deleteaddress(id);
	}
	
	
	@PostMapping("/saveTruck")
	public ResponseEntity<ResponseStructure<Truck>> saveTruck(@RequestBody TruckDto truckDto) {
		return truckService.saveTruck(truckDto);
	}
	@PostMapping("/findTruckById/{id}")
	public ResponseEntity<ResponseStructure<Truck>> findTruckById(@PathVariable int id) {
		return truckService.findtruckById(id);
	}
	@PostMapping("/deleteTruckByid/{id}")
	public ResponseEntity<ResponseStructure<Truck>> deletetruckByid(@PathVariable int id) {
		return truckService.deletetruck(id);
	}
	
	
	
	@PostMapping("/saveCarrier")
	public ResponseEntity<ResponseStructure<Carrier>> saveCarrier(@RequestBody Carrier carrier) {
		return carrierService.saveCarrier(carrier);
	}
	@PostMapping("/findCarrierById/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> findCarrierById(@PathVariable int id) {
		return carrierService.findcarrierById(id);
	}
	@PostMapping("/deleteCarrierByid/{id}")
	public ResponseEntity<ResponseStructure<Carrier>> deletecarrierByid(@PathVariable int id) {
		return carrierService.deletecarrier(id);
	}
	
	
	
	@PostMapping("/saveDriver")
	public ResponseEntity<ResponseStructure<Driver>> saveDriver(@RequestBody DriverDto driverDto) {
		return driverService.saveDriver(driverDto);
	}
	@PostMapping("/findDriverById/{id}")
	public ResponseEntity<ResponseStructure<Driver>> findDriverById(@PathVariable int id) {
		return driverService.finddriverById(id);
	}
	@PostMapping("/deleteDriverByid/{id}")
	public ResponseEntity<ResponseStructure<Driver>> deletedriverByid(@PathVariable int id) {
		return driverService.deletedriver(id);
	}
	
	
	
	@PostMapping("/updatedriver/{driverid}/assigncarrier/{carrierid}/assigntruck/{truckid}")
	public ResponseEntity<ResponseStructure<Driver>> updatedriver(@PathVariable int driverid ,@PathVariable int carrierid ,@PathVariable int truckid) {
			return driverService.updatedriver(driverid,carrierid,truckid);
	}
	
	
	@PostMapping("/updateorderbyid/{orderid}/assigncarrier/{truckid}")
	public ResponseEntity<ResponseStructure<Order>> updateorder(@PathVariable int orderid,@PathVariable int truckid ){
		return orderService.updateorder(orderid,truckid);
	}
	 @PostMapping("/updateOrder/{orderid}/updateLoading")
		 public ResponseEntity<ResponseStructure<Order>> updateOrdLoading(@PathVariable int orderid, @RequestBody LoadingDto ldto) {
			return orderService.updateOrdLoadingdriver(orderid,ldto);
		 }
	 
	 @PostMapping("/updateOrder/{orderid}/updateUnLoading")
	 public ResponseEntity<ResponseStructure<Order>> updateOrdUnLoading(@PathVariable int orderid, @RequestBody  UnLoadingDto undto) {
		return orderService.updateOrdUnLoadingdriver(orderid,undto);
	 }
	 
	
}
