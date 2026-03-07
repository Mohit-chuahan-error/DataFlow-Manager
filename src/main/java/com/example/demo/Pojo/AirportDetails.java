package com.example.demo.Pojo;

import java.util.Date;

public class AirportDetails {

    private int id;
    private String city;
    private String airport_code;
    private String airport_name;
    private int status;
    private boolean has_helipad;
    private String helipad_code; // Can be null
    private String helipad_name; // Can be null
    private Date created_at;
    private Date updated_at;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getAirport_code() {
		return airport_code;
	}
	public void setAirport_code(String airport_code) {
		this.airport_code = airport_code;
	}
	public String getAirport_name() {
		return airport_name;
	}
	public void setAirport_name(String airport_name) {
		this.airport_name = airport_name;
	}
	public int getStatus() {
		return status;
	}
	public void setStatus(int status) {
		this.status = status;
	}
	public boolean isHas_helipad() {
		return has_helipad;
	}
	public void setHas_helipad(boolean has_helipad) {
		this.has_helipad = has_helipad;
	}
	public String getHelipad_code() {
		return helipad_code;
	}
	public void setHelipad_code(String helipad_code) {
		this.helipad_code = helipad_code;
	}
	public String getHelipad_name() {
		return helipad_name;
	}
	public void setHelipad_name(String helipad_name) {
		this.helipad_name = helipad_name;
	}
	public Date getCreated_at() {
		return created_at;
	}
	public void setCreated_at(Date created_at) {
		this.created_at = created_at;
	}
	public Date getUpdated_at() {
		return updated_at;
	}
	public void setUpdated_at(Date updated_at) {
		this.updated_at = updated_at;
	}
	@Override
	public String toString() {
		return "ExternalApiResponse [id=" + id + ", city=" + city + ", airport_code=" + airport_code + ", airport_name="
				+ airport_name + ", status=" + status + ", has_helipad=" + has_helipad + ", helipad_code="
				+ helipad_code + ", helipad_name=" + helipad_name + ", created_at=" + created_at + ", updated_at="
				+ updated_at + "]";
	}
    
    
}
