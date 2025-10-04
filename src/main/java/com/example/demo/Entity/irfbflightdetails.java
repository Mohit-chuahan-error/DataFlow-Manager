package com.example.demo.Entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "IR_FB_FLIGHT_DETAILS")
public class irfbflightdetails {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "OID")
	    private Long oid;

	    @Column(name = "ORIGIN")
	    private String origin;

	    @Column(name = "DESTINATION")
	    private String destination;

	    @Column(name = "AIRLINE_NAME")
	    private String airlineName;

	    @Column(name = "AIRLINE_CODE")
	    private String airlineCode;

	    @Column(name = "FLIGHT_NUMBER")
	    private String flightNumber;

	    @Column(name = "DEPARTURE_TIME")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date departureTime;

	    @Column(name = "ARRIVAL_TIME")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date arrivalTime;

	    @Column(name = "CREATION_TIME")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date creationTime;

		public Long getOid() {
			return oid;
		}

		public void setOid(Long oid) {
			this.oid = oid;
		}

		public String getOrigin() {
			return origin;
		}

		public void setOrigin(String origin) {
			this.origin = origin;
		}

		public String getDestination() {
			return destination;
		}

		public void setDestination(String destination) {
			this.destination = destination;
		}

		public String getAirlineName() {
			return airlineName;
		}

		public void setAirlineName(String airlineName) {
			this.airlineName = airlineName;
		}

		public String getAirlineCode() {
			return airlineCode;
		}

		public void setAirlineCode(String airlineCode) {
			this.airlineCode = airlineCode;
		}

		public String getFlightNumber() {
			return flightNumber;
		}

		public void setFlightNumber(String flightNumber) {
			this.flightNumber = flightNumber;
		}

		public Date getDepartureTime() {
			return departureTime;
		}

		public void setDepartureTime(Date departureTime) {
			this.departureTime = departureTime;
		}

		public Date getArrivalTime() {
			return arrivalTime;
		}

		public void setArrivalTime(Date arrivalTime) {
			this.arrivalTime = arrivalTime;
		}

		public Date getCreationTime() {
			return creationTime;
		}

		public void setCreationTime(Date creationTime) {
			this.creationTime = creationTime;
		}

		@Override
		public String toString() {
			return "irfbflightdetails [oid=" + oid + ", origin=" + origin + ", destination=" + destination
					+ ", airlineName=" + airlineName + ", airlineCode=" + airlineCode + ", flightNumber=" + flightNumber
					+ ", departureTime=" + departureTime + ", arrivalTime=" + arrivalTime + ", creationTime="
					+ creationTime + "]";
		}

	    
}