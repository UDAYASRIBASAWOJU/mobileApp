package com.lpu.mobileApp.service;

import java.util.List;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import com.lpu.mobileApp.dto.MobileDTO;
import com.lpu.mobileApp.entity.Mobile;
import com.lpu.mobileApp.exception.ResourceNotFounddException;
import com.lpu.mobileApp.repository.MobileRepository;



@Service
public class MobileServiceImpl implements MobileService{
	
	@Autowired
	private MobileRepository repository;
	
	@Autowired
    private ModelMapper modelMapper;
	
	@Override
	public MobileDTO saveMobile(MobileDTO dto) {
		Mobile mobile = modelMapper.map(dto, Mobile.class);
		
		Mobile saveMobile = repository.save(mobile);
		
		return modelMapper.map(saveMobile, MobileDTO.class);
	}
	
	@Override
	@Cacheable
	public List<Mobile> findAllMobiles() {
		return repository.findAll();
	}
	
	@Override
	@Cacheable(value = "mobile", key = "#id")
	public Mobile findMobileById(int id) {
		return repository.findById(id).orElseThrow(() -> new ResourceNotFounddException("Mobile with id " + id + " not found"));
	}
	
	@Override
	@CachePut(value = "mobile", key = "#id")
	public MobileDTO updateMobileById(int id, MobileDTO dto) {
		Mobile mobile = findMobileById(id);
		
		dto.setBrandName(mobile.getBrandName());
		dto.setModelName(mobile.getModelName());
		dto.setPrice(mobile.getPrice());
		dto.setRam(mobile.getRam());
		dto.setStorage(mobile.getStorage());
		dto.setColor(mobile.getColor());
		
		return dto;
	}
	
	@Override
	@CacheEvict(value = "mobile", key = "#id")
	public void deleteMobileById(int id) {
		repository.deleteById(id);
	}
	
	@Override
	public MobileDTO findMobileeByBrandName(String brandName) {
		Mobile mobile = repository.findMobileByBrandName(brandName);
		
		return modelMapper.map(mobile, MobileDTO.class);
	}
	
}
