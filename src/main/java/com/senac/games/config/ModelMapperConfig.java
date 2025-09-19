package com.senac.games.config;

import com.senac.games.dto.request.InscricaoDTORequest;
import com.senac.games.entity.Inscricao;
import org.modelmapper.ModelMapper;
import org.modelmapper.TypeMap;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ModelMapperConfig {
    @Bean
    public ModelMapper modelMapper(){
        ModelMapper modelMapper = new ModelMapper();
        modelMapper.getConfiguration().setAmbiguityIgnored(true);
        modelMapper.createTypeMap(InscricaoDTORequest.class, Inscricao.class)
            .addMappings(mapper -> {
                mapper.map(InscricaoDTORequest::getData, Inscricao::setData);
                mapper.map(InscricaoDTORequest::getStatus, Inscricao::setStatus);
            });
        return modelMapper;
    }
}
