package com.Propoj.Fullstack_backend.reposistory;

import com.Propoj.Fullstack_backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserReposistory extends JpaRepository<User,Long>{//model classname(user) and primaryKey of table(Long)

}
