package com.dhanraj.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.dhanraj.entity.Address;

public interface AddressRepo extends JpaRepository<Address, Integer>{

}
