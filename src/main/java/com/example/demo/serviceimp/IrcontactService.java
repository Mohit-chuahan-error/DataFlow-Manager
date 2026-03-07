package com.example.demo.serviceimp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.Entity.Ircontact;
import com.example.demo.Pojo.IrcontactRequest;
import com.example.demo.Repositry.IrcontactRepository;

@Service
public class IrcontactService {
	
	@Autowired
	IrcontactRepository repository;
	
	public Ircontact save(IrcontactRequest ircontact) {
		
		
		 Ircontact entity = new Ircontact();

	        entity.setTrain(ircontact.getTrain());
	        entity.setAddressone(ircontact.getAddressone());
	        entity.setAddresstwo(ircontact.getAddresstwo());
	        entity.setAddressthree(ircontact.getAddressthree());

	        // Convert list to comma separated string
	        entity.setAdditional_address(String.join(",", ircontact.getAdditional_address()));
	        entity.setContactNo(ircontact.getContactNo());
	        entity.setTollFree(String.join(",", ircontact.getTollFree()));

		
		  return repository.save(entity);
	}

	public Ircontact excel() {
		
		return null;
	}

}
