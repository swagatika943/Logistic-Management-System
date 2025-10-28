package com.alpha.ABCLogistics.Entity;
import org.springframework.beans.factory.annotation.Autowired;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "orders")
public class Order {
	@Id
	private int id;
	private String orderdate;
	private String status="placed";
	private int cost;
	private String email;
	
	@Autowired
	@OneToOne(cascade = CascadeType.ALL)
	private Carrier carrier;
	
	@Autowired
	@OneToOne(cascade = CascadeType.ALL)
	private Cargo cargo;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "Loadingaddress_id")
	private Loading loading;
	
	@ManyToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "UnLoadingaddress_id")
	private Unloading unloading;
	
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getOrderdate() {
		return orderdate;
	}
	public void setOrderdate(String orderdate) {
		this.orderdate = orderdate;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public int getCost() {
		return cost;
	}
	public void setCost(int cost) {
		this.cost = cost;
	}
	public Carrier getCarrier() {
		return carrier;
	}
	public void setCarrier(Carrier carrier) {
		this.carrier = carrier;
	}
	public Cargo getCargo() {
		return cargo;
	}
	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}
	public Loading getLoading() {
		return loading;
	}
	public void setLoading(Loading loading) {
		this.loading = loading;
	}
	public Unloading getUnloading() {
		return unloading;
	}
	public void setUnloading(Unloading unloading) {
		this.unloading = unloading;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Order(int id, String orderdate, String status, int cost, String email, Carrier carrier, Cargo cargo,
			Loading loading, Unloading unloading) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.status = status;
		this.cost = cost;
		this.email = email;
		this.carrier = carrier;
		this.cargo = cargo;
		this.loading = loading;
		this.unloading = unloading;
	}
	public Order() {
		super();
	}
	
}