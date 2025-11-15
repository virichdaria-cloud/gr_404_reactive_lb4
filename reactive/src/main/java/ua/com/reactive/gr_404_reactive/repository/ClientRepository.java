package ua.com.reactive.gr_404_reactive.repository;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import ua.com.reactive.gr_404_reactive.entity.Client;

@Repository
public interface ClientRepository extends ReactiveCrudRepository<Client, Long> {

}