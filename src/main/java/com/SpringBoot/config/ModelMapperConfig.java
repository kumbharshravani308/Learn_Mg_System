package com.SpringBoot.config;

import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Repository;
import org.springframework.validation.support.BindingAwareModelMap;

@Repository
public class ModelMapperConfig {

	@Bean
	public ModelMapper getModelMap() {
		return new ModelMapper();
	}
}