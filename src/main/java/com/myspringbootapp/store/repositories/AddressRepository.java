package com.myspringbootapp.store.repositories;

import com.myspringbootapp.store.entities.Address;
import org.springframework.data.repository.CrudRepository;

public interface AddressRepository extends CrudRepository<Address, Long> {
}