package com.alpha.ABCLogistics.Dto;

public class OrderDto {
	private int id;
	private String orderdate;
	private int cargoid;
	private String email;
	private String cargoname;
	private String cargodescription;
	private int cargoweight;
	private int cargocount;

	public OrderDto() {
		super();
	}
	public OrderDto(int id, String orderdate, int cargoid, String email, String cargoname, String cargodescription,
			int cargoweight, int cargocount, int loadingaddid, int unloadingaddid) {
		super();
		this.id = id;
		this.orderdate = orderdate;
		this.cargoid = cargoid;
		this.email = email;
		this.cargoname = cargoname;
		this.cargodescription = cargodescription;
		this.cargoweight = cargoweight;
		this.cargocount = cargocount;
		this.loadingaddid = loadingaddid;
		this.unloadingaddid = unloadingaddid;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	@Override
	public String toString() {
		return "OrderDto [id=" + id + ", orderdate=" + orderdate + ", cargoid=" + cargoid + ", cargoname=" + cargoname
				+ ", cargodescription=" + cargodescription + ", cargoweight=" + cargoweight + ", cargocount="
				+ cargocount + ", loadingaddid=" + loadingaddid + ", unloadingaddid=" + unloadingaddid + "]";
	}
	
	private int loadingaddid;
	private int unloadingaddid;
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
	public int getCargoid() {
		return cargoid;
	}
	public void setCargoid(int cargoid) {
		this.cargoid = cargoid;
	}
	public String getCargoname() {
		return cargoname;
	}
	public void setCargoname(String cargoname) {
		this.cargoname = cargoname;
	}
	public String getCargodescription() {
		return cargodescription;
	}
	public void setCargodescription(String cargodescription) {
		this.cargodescription = cargodescription;
	}
	public int getCargoweight() {
		return cargoweight;
	}
	public void setCargoweight(int cargoweight) {
		this.cargoweight = cargoweight;
	}
	public int getCargocount() {
		return cargocount;
	}
	public void setCargocount(int cargocount) {
		this.cargocount = cargocount;
	}
	public int getLoadingaddid() {
		return loadingaddid;
	}
	public void setLoadingaddid(int loadingaddid) {
		this.loadingaddid = loadingaddid;
	}
	public int getUnloadingaddid() {
		return unloadingaddid;
	}
	public void setUnloadingaddid(int unloadingaddid) {
		this.unloadingaddid = unloadingaddid;
	}
	

}
