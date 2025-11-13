package com.usermangment.repository;

import com.usermangment.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

    @Query(value = "SELECT * FROM ap_user WHERE email=:email and deleted=:deleted", nativeQuery = true)
    Optional<User> findByEmail(@Param("email") String email, @Param("deleted") boolean deleted);

    @Query(value = "SELECT * FROM ap_user WHERE user_id = CAST(?1 AS bigint) and deleted=?2", nativeQuery = true)
    Optional<User> findByIdUser(String userId, boolean deleted);

    @Query(value = "SELECT * FROM ap_user WHERE deleted=?1", nativeQuery = true)
    Optional<List<User>> findAllUser(boolean deleted);

    @Modifying
    @Transactional
    @Query(value = "UPDATE ap_user SET user_name = :userName, email = :email  WHERE user_id = :userId and deleted=:deleted", nativeQuery = true)
    int update(@Param("userName") String userName, @Param("email") String email, @Param("userId") Long userId, @Param("deleted") boolean deleted);

    @Modifying
    @Transactional
    @Query(value = "UPDATE ap_user SET deleted = true WHERE user_id = :userId and deleted=:deleted", nativeQuery = true)
    int delete(@Param("userId") Long userId, @Param("deleted") boolean deleted);
}
