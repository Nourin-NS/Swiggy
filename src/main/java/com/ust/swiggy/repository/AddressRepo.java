package com.ust.swiggy.repository;

import com.ust.swiggy.dto.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepo extends JpaRepository<Address,Integer> {
}
