package com.myspringbootapp.store.repositories;

import com.myspringbootapp.store.entities.Category;
import org.springframework.data.repository.CrudRepository;

public interface CategoryRepository extends CrudRepository<Category, Byte> {
}