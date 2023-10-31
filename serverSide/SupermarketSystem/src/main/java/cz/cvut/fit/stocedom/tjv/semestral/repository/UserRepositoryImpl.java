package cz.cvut.fit.stocedom.tjv.semestral.repository;

import cz.cvut.fit.stocedom.tjv.semestral.entities.User;
import org.springframework.stereotype.Repository;

@Repository
public class UserRepositoryImpl extends InMemoryRepository<User, String> implements UserRepository
{
}
