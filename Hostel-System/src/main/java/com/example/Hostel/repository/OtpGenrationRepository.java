package com.example.Hostel.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.stereotype.Repository;

import com.example.Hostel.entity.OtpGenration;

@Repository
public interface OtpGenrationRepository extends JpaRepository<OtpGenration, Integer> {

	public Optional<OtpGenration> findByEmail(String email);

	@Modifying
	public void deleteByEmail(String email);
	
	public boolean existsByEmail(String email);

}
