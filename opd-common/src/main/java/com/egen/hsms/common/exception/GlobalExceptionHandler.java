package com.egen.hsms.common.exception;

import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpMediaTypeNotAcceptableException;
import org.springframework.web.HttpMediaTypeNotSupportedException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.multipart.support.MissingServletRequestPartException;
import org.springframework.web.servlet.NoHandlerFoundException;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import com.egen.hsms.common.model.ApiResponseEntityFactory;


@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{

	
	@Autowired 
	private  ApiResponseEntityFactory responseFactory;
	@Autowired 
	private  ErrorLogger errorLogger;
	    
	
	 @ExceptionHandler({Exception.class})
	    public ResponseEntity<Object> handleGlobalException(Exception ex) {
	        UUID exceptionUUID = errorLogger.logError(ex);
	        return responseFactory.internal(ex.getMessage(), exceptionUUID);
	    }

	    @Override
	    protected ResponseEntity<Object> handleMissingServletRequestPart(MissingServletRequestPartException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        ResponseEntity<Object> objectResponseEntity = super.handleMissingServletRequestPart(ex, headers, status, request);
	        return responseFactory.from(objectResponseEntity, ex.getMessage());
	    }

	    @Override
	    protected ResponseEntity<Object> handleHttpRequestMethodNotSupported(HttpRequestMethodNotSupportedException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        ResponseEntity<Object> objectResponseEntity = super.handleHttpRequestMethodNotSupported(ex, headers, status, request);
	        return responseFactory.from(objectResponseEntity);
	    }

	    @Override
	    protected ResponseEntity<Object> handleHttpMediaTypeNotAcceptable(HttpMediaTypeNotAcceptableException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        ResponseEntity<Object> objectResponseEntity = super.handleHttpMediaTypeNotAcceptable(ex, headers, status, request);
	        return responseFactory.from(objectResponseEntity);
	    }

	    @Override
	    protected ResponseEntity<Object> handleNoHandlerFoundException(NoHandlerFoundException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        return responseFactory.notFound();
	    }

	    @Override
	    protected ResponseEntity<Object> handleMissingServletRequestParameter(MissingServletRequestParameterException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        ResponseEntity<Object> objectResponseEntity = super.handleMissingServletRequestParameter(ex, headers, status, request);
	        return responseFactory.from(objectResponseEntity);
	    }

	    @Override
	    protected ResponseEntity<Object> handleHttpMediaTypeNotSupported(HttpMediaTypeNotSupportedException ex, HttpHeaders headers, HttpStatus status, WebRequest request) {
	        ResponseEntity<Object> objectResponseEntity = super.handleHttpMediaTypeNotSupported(ex, headers, status, request);
	        return responseFactory.from(objectResponseEntity);
	    }

	  
}
