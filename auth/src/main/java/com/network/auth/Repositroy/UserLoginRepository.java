package com.network.auth.Repositroy;

import com.network.auth.entity.UserLoginInformation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserLoginRepository extends JpaRepository<UserLoginInformation,Long> {
    List<UserLoginInformation> findByUserGroup_UserEmail(String userGroup);
}
