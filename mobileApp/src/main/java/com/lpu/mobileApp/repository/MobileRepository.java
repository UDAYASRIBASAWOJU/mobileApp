package com.lpu.mobileApp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.lpu.mobileApp.entity.Mobile;

@Repository
public interface MobileRepository extends JpaRepository<Mobile, Integer>{

	Mobile findMobileByBrandName(String brandName);
}
