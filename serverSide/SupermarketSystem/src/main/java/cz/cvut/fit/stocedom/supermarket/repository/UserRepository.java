package cz.cvut.fit.stocedom.supermarket.repository;

import cz.cvut.fit.stocedom.supermarket.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, String>
{
}
