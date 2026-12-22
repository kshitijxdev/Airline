package com.shukla.service;

import com.shukla.domain.AncillaryMetadata;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Convert;
import tools.jackson.databind.ObjectMapper;

@Convert
public class AncillaryMetadataConverter implements
        AttributeConverter<AncillaryMetadata, String>{

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Override
    public String convertToDatabaseColumn(AncillaryMetadata ancillaryMetadata) {

        if(ancillaryMetadata==null)return null;

        try{
            return objectMapper.writeValueAsString(ancillaryMetadata);
        }catch (){

        }
    }

    @Override
    public AncillaryMetadata convertToEntityAttribute(String dbData) {
        return null;
    }
}
