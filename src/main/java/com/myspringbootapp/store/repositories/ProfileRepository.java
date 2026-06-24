package com.myspringbootapp.store.repositories;

import com.myspringbootapp.store.entities.Profile;
import org.springframework.data.repository.CrudRepository;

public interface ProfileRepository extends CrudRepository<Profile, Long> {
}