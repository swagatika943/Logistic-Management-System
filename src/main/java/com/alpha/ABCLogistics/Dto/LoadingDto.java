package com.alpha.ABCLogistics.Dto;

public class LoadingDto {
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
	public LoadingDto(String date, String time) {
		super();
		this.date = date;
		this.time = time;
	}
	public LoadingDto() {
		// TODO Auto-generated constructor stub
	}
	
}
