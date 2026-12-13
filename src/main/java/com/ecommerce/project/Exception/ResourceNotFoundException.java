package com.ecommerce.project.Exception;

public class ResourceNotFoundException extends  RuntimeException{
    String resouceName;
    String field;
    String fieldName;
    String fieldId;
    public ResourceNotFoundException()
    {

    }
    public ResourceNotFoundException(String resouceName,String field,String fieldId)
    {
        super(String.format("%s not found with %s:%s",resouceName,field,fieldId));
        this.resouceName=resouceName;
        this.field=field;
        this.fieldId=fieldId;
    }





}
