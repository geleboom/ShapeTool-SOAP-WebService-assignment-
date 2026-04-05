package com.assignment.shapetool.exception;

import org.springframework.ws.soap.server.endpoint.annotation.SoapFault;
import org.springframework.ws.soap.server.endpoint.annotation.FaultCode;

@SoapFault(faultCode = FaultCode.CUSTOM, customFaultCode = "{http://www.woldia.edu/shapetool}INVALID_PARAMETER")
public class InvalidShapeParameterException extends RuntimeException {
    public InvalidShapeParameterException(String message) {
        super(message);
    }
}