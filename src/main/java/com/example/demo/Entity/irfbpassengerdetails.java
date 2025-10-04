package com.example.demo.Entity;

import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "IR_FB_PASSENGER_DETAILS")
public class irfbpassengerdetails {

	 @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name = "OID")
	    private Long oid;

	    @Column(name = "NAME")
	    private String name;

	    @Column(name = "LAST_NAME")
	    private String lastName;

	    @Column(name = "PHONE_NUMBER")
	    private String phoneNumber;

	    @Column(name = "TYPE")
	    private String type;

	    @Column(name = "CREATION_TIME")
	    @Temporal(TemporalType.TIMESTAMP)
	    private Date creationTime;

		public Long getOid() {
			return oid;
		}

		public void setOid(Long oid) {
			this.oid = oid;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public String getLastName() {
			return lastName;
		}

		public void setLastName(String lastName) {
			this.lastName = lastName;
		}

		public String getPhoneNumber() {
			return phoneNumber;
		}

		public void setPhoneNumber(String phoneNumber) {
			this.phoneNumber = phoneNumber;
		}

		public String getType() {
			return type;
		}

		public void setType(String type) {
			this.type = type;
		}

		public Date getCreationTime() {
			return creationTime;
		}

		public void setCreationTime(Date creationTime) {
			this.creationTime = creationTime;
		}

		@Override
		public String toString() {
			return "irfbpassengerdetails [oid=" + oid + ", name=" + name + ", lastName=" + lastName + ", phoneNumber="
					+ phoneNumber + ", type=" + type + ", creationTime=" + creationTime + "]";
		}
	    
	    
	    
}
