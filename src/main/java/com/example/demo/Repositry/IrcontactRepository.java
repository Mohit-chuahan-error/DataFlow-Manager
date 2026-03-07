package com.example.demo.Repositry;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.demo.Entity.Ircontact;

@Repository
public interface IrcontactRepository extends JpaRepository<Ircontact, String> {


}
