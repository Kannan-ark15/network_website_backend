package com.network.auth.Repositroy;

import com.network.auth.entity.UserGroups;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserGroupRepository extends JpaRepository<UserGroups,Long>{

    Optional<UserGroups> findByEmail(String email);
}
