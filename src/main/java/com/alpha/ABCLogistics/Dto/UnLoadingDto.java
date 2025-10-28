package com.alpha.ABCLogistics.Dto;

public class UnLoadingDto {
	private String date;
	private String time;
	public String getDate() {
		return date;
	}
	public void setDate(String date) {
		this.date = date;
	}
	public String getTime() {
		return time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	public UnLoadingDto(String date, String time) {
		super();
		this.date = date;
		this.time = time;
	}
	public UnLoadingDto() {
		// TODO Auto-generated constructor stub
	}
	
	

}
