package com.adityasuryawanshi.spring5webapp.repositories;

import com.adityasuryawanshi.spring5webapp.book;
import org.springframework.data.repository.CrudRepository;

public interface bookrepositories extends CrudRepository<book, Long> {}
