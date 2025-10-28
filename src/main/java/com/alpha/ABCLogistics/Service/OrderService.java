package com.alpha.ABCLogistics.Service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.ABCLogistics.Dto.LoadingDto;
import com.alpha.ABCLogistics.Dto.OrderDto;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Dto.UnLoadingDto;
import com.alpha.ABCLogistics.Entity.Address;
import com.alpha.ABCLogistics.Entity.Cargo;
import com.alpha.ABCLogistics.Entity.Loading;
import com.alpha.ABCLogistics.Entity.Order;
import com.alpha.ABCLogistics.Entity.Truck;
import com.alpha.ABCLogistics.Entity.Unloading;
import com.alpha.ABCLogistics.Exception.CargoWeightIsMoreThanTruckCapacityException;
import com.alpha.ABCLogistics.Exception.CarrierNotAssingedToTheOrder;
import com.alpha.ABCLogistics.Exception.LoadingAddressNotFoundException;
import com.alpha.ABCLogistics.Exception.LoadingIsNotAssignedToOrder;
import com.alpha.ABCLogistics.Exception.OrderAlreadyCancleException;
import com.alpha.ABCLogistics.Exception.OrderIdNotPresentException;
import com.alpha.ABCLogistics.Exception.SameAdressNotPosibleException;
import com.alpha.ABCLogistics.Exception.TruckNotFoundException;
import com.alpha.ABCLogistics.Exception.UnloadingAddressNotFoundException;
import com.alpha.ABCLogistics.Repository.AddressRepository;
import com.alpha.ABCLogistics.Repository.OrderRepository;
import com.alpha.ABCLogistics.Repository.TruckRepository;

@Service
public class OrderService {

	@Autowired
	OrderRepository orderRepository;
	
	@Autowired
	AddressRepository addressRepository;
	
	@Autowired
	TruckRepository truckRepository;
	@Autowired
	MailService mailService;
	
	
	public ResponseEntity<ResponseStructure<Order>> placeUserOrder(OrderDto orderdto) {
		// TODO Auto-generated method stub
		Order ord = new Order();
		ord.setEmail(orderdto.getEmail());
		ord.setId(orderdto.getId());
		ord.setOrderdate(orderdto.getOrderdate());
		int cost = 10*(orderdto.getCargoweight()*orderdto.getCargocount());
		ord.setCost(cost);
		
		Cargo cargo = new Cargo();
		cargo.setId(orderdto.getCargoid());
		cargo.setName(orderdto.getCargoname());
		cargo.setDescription(orderdto.getCargodescription());
		cargo.setWeight(orderdto.getCargoweight());
		cargo.setCount(orderdto.getCargocount());
		ord.setCargo(cargo);
		
		
		Loading loading = new Loading();
		Optional<Address>  loadingaddressOptional = addressRepository.findById(orderdto.getLoadingaddid());
		if(!loadingaddressOptional.isPresent()) {
			throw new LoadingAddressNotFoundException();
		}
		Address loadingAddress =  loadingaddressOptional.get();
		loading.setAddress(loadingAddress);
		ord.setLoading(loading);
		
		Unloading unloading = new Unloading();
		Optional<Address>  unloadingaddressOptional  = addressRepository.findById(orderdto.getUnloadingaddid());
		if(!unloadingaddressOptional.isPresent()) {
			throw new UnloadingAddressNotFoundException();
		}
		
		Address unloadingAddress = unloadingaddressOptional.get();
		unloading.setAddress(unloadingAddress);
		ord.setUnloading(unloading);
		
		
		if(loadingAddress == unloadingAddress) {
			throw new SameAdressNotPosibleException();
		}
		Order saveOrder=  orderRepository.save(ord);
		ResponseStructure<Order> responseStructure = new ResponseStructure<Order>();
		responseStructure.setData(saveOrder);
		responseStructure.setMessage("Order Saved");
		responseStructure.setStatuscode(HttpStatus.CREATED.value());
		
		String tomail = saveOrder.getEmail();
		String subject="Order Have Been Placed";
		String content = "order is placed from"+ord.getLoading().getAddress()+"to"+ord.getUnloading().getAddress();
		mailService.sendMail(tomail, subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(responseStructure,HttpStatus.CREATED);
	}
	

    public ResponseEntity<ResponseStructure<Order>> updateorder(int orderid, int truckid) {
		
		Order order=orderRepository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
		if(order.getStatus()=="cancleOrder"){
			throw new OrderAlreadyCancleException();
		}
		
		
		Truck truck=truckRepository.findById(truckid).orElseThrow(()->new TruckNotFoundException());
		Cargo cargo=order.getCargo();
		int cargoWeigth=cargo.getWeight();
		int cargoCount = cargo.getCount();
		int totalWeightOfOrder = cargoWeigth*cargoCount;  // (cargo.getWeight()*cargo.getCount());
	
		
		int truckcapacity=truck.getCapacity();
		if(truckcapacity>=totalWeightOfOrder)
		{
			order.setCarrier(truck.getCarrier());
			truck.setCapacity(truck.getCapacity()-totalWeightOfOrder);
			truckRepository.save(truck);
		}
		else
		{
			throw new CargoWeightIsMoreThanTruckCapacityException();
		}
		
		Order updatedorder=orderRepository.save(order);
		
		ResponseStructure<Order> rs= new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Order Updated");
		rs.setData(updatedorder);
		
		String tomail = updatedorder.getEmail();
		String subject = "Carrier is Assigned from Order ";
		String content = "Details od the carrier"+updatedorder.getCarrier().getName() + "Assign to your order";
		mailService.sendMail(tomail, subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.OK);
	}


	public ResponseEntity<ResponseStructure<Order>> updateOrdLoadingdriver(int orderid, LoadingDto ldto) {
		// TODO Auto-generated method stub
		Order ord = orderRepository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
		if(ord.getCarrier()==null) {
			throw new CarrierNotAssingedToTheOrder();
		}
		
		
		ord.getLoading().setDate(ldto.getDate());
		ord.getLoading().setTime(ldto.getTime());
		ord.setStatus("pending");
		
		orderRepository.save(ord);
		ResponseStructure<Order> rs= new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Order pending");
		rs.setData(ord);
		
		String tomail = ord.getEmail();
		String subject = "Order is Penning ";
		String content =  ord.getCargo().getName()+"Now from warmhouse is Starting Loading " + ord.getLoading().getDate() +"time of the Loading  " +ord.getLoading().getTime();
		mailService.sendMail(tomail, subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.CREATED);
		
		
	}


	public ResponseEntity<ResponseStructure<Order>> updateOrdUnLoadingdriver(int orderid, UnLoadingDto undto) {
		// TODO Auto-generated method stub
		Order ord = orderRepository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
		
		if(!ord.getStatus().equals("pending")) {
			throw new LoadingIsNotAssignedToOrder();
		}
		
		ord.getUnloading().setDate(undto.getDate());
		ord.getUnloading().setTime(undto.getTime());
		ord.setStatus("Order Delivered");
		
		orderRepository.save(ord);
		ResponseStructure<Order> rs= new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.ACCEPTED.value());
		rs.setMessage("Orderd Delivered");
		rs.setData(ord);
		
		String tomail = ord.getEmail();
		String Subject ="Order Delivery";
		String content = ord.getCargo().getName()+"Now from warmhouse is Starting Unloading " + ord.getUnloading().getDate() +"time of the UnLoading  " +ord.getUnloading().getTime();
		mailService.sendMail(tomail, Subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.ACCEPTED);
		
		
	}


	public ResponseEntity<ResponseStructure<Order>> cancelOrder(int orderid) {
		// TODO Auto-generated method stub
		Order ord = orderRepository.findById(orderid).orElseThrow(()-> new OrderIdNotPresentException());
		if(ord.getStatus().equals("placed")) {
			ord.setStatus("cancled");
			orderRepository.save(ord);
		}
		ResponseStructure<Order> rs= new ResponseStructure<Order>();
		rs.setStatuscode(HttpStatus.ACCEPTED.value());
		rs.setMessage("Orderd Cancled");
		rs.setData(ord);
		
		String tomail = ord.getEmail();
		String Subject ="Order Cancled";
		String content = ord.getCargo().getName()+"Order Cancled ";
		mailService.sendMail(tomail, Subject, content);
		return new ResponseEntity<ResponseStructure<Order>>(rs,HttpStatus.ACCEPTED);
	}


}
