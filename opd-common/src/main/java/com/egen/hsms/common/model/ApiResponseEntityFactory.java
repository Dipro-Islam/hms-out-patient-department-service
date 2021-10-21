package com.egen.hsms.common.model;

import java.util.UUID;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import static java.util.Objects.requireNonNull;

import java.util.LinkedHashMap;

@Component
public class ApiResponseEntityFactory {
	
	public static final String MESSAGE = "Message";
	public static final String CODE = "Code";
	public static final String STATUS = "Status";
	public static final String DATA = "Data";
	public static final String EXCEPTION = "Exception";

    public ResponseEntity<Object> from(ResponseEntity<Object> originalEntity, String message) {
        requireNonNull(originalEntity);

        RestApiResponse error = RestApiResponse.builder(originalEntity.getStatusCode())
                .withMessage(message)
                .withErrorCode(RestApiResultCode.C003)
                .build();

        return ResponseEntity
                .status(originalEntity.getStatusCode())
                .headers(originalEntity.getHeaders())
                .body(error);
    }

    public ResponseEntity<Object> from(ResponseEntity<Object> originalEntity) {
        requireNonNull(originalEntity);

        RestApiResponse error = RestApiResponse.builder(originalEntity.getStatusCode())
                .withMessage(originalEntity.toString())
                .withErrorCode(RestApiResultCode.C003)
                .build();

        return ResponseEntity
                .status(originalEntity.getStatusCode())
                .headers(originalEntity.getHeaders())
                .body(error);
    }

    public ResponseEntity<Object> notFound() {
        RestApiResponse error = RestApiResponse.builder(HttpStatus.NOT_FOUND)
                .withErrorCode(RestApiResultCode.C002)
                .withMessage("Resource not found.")
                .build();
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(error);
    }


	public ResponseEntity<Object> notFound(String message) {
		RestApiResponse error = RestApiResponse.builder(HttpStatus.NOT_FOUND)
				.withErrorCode(RestApiResultCode.C002)
				.withMessage(message)
				.build();
		return ResponseEntity
				.status(HttpStatus.NOT_FOUND)
				.body(error);
	}

    public ResponseEntity<Object> badRequest(String message) {
        RestApiResponse error = RestApiResponse.builder(HttpStatus.BAD_REQUEST)
                .withErrorCode(RestApiResultCode.C002)
                .withMessage(message)
                .build();
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(error);
    }

    public ResponseEntity<Object> internal(Throwable ex) {
        requireNonNull(ex);

        RestApiResponse error = RestApiResponse.internalServerError(ex.getMessage());
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }

    public ResponseEntity<Object> internal(String message, UUID exceptionUUID) {
        requireNonNull(exceptionUUID);

        RestApiResponse error = RestApiResponse.internalServerError(message, exceptionUUID);
        return ResponseEntity
                .status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(error);
    }

	public ResponseEntity<Object> success(String message,HttpStatus status) {
		return ResponseEntity.status(status).body(new ApiResponse(true,message));
	}

	public  ResponseEntity<Object> saveResponse(String message) {
		LinkedHashMap<String, Object> apiResponse = new LinkedHashMap<>();
		apiResponse.put(MESSAGE, message);
		apiResponse.put(CODE, HttpStatus.CREATED.value());
		apiResponse.put(STATUS, Boolean.TRUE);
		return new ResponseEntity<Object>(apiResponse, new HttpHeaders(), HttpStatus.OK);
	}

	public  ResponseEntity<Object> updateResponse(String message) {
		LinkedHashMap<String, Object> apiResponse = new LinkedHashMap<>();
		apiResponse.put(MESSAGE, message);
		apiResponse.put(CODE, HttpStatus.OK.value());
		apiResponse.put(STATUS, Boolean.TRUE);
		return new ResponseEntity<Object>(apiResponse, new HttpHeaders(), HttpStatus.OK);
	}

	public  ResponseEntity<Object> getResponse(Object object) {
		LinkedHashMap<String, Object> apiResponse = new LinkedHashMap<>();
		apiResponse.put(DATA, object);
		apiResponse.put(CODE, HttpStatus.OK.value());
		apiResponse.put(STATUS, Boolean.TRUE);
		return new ResponseEntity<Object>(apiResponse, new HttpHeaders(), HttpStatus.OK);
	}

	public  ResponseEntity<Object> deleteResponse(String message) {
		LinkedHashMap<String, Object> apiResponse = new LinkedHashMap<>();
		apiResponse.put(MESSAGE, message);
		apiResponse.put(CODE, HttpStatus.OK.value());
		apiResponse.put(STATUS, Boolean.TRUE);
		return new ResponseEntity<Object>(apiResponse, new HttpHeaders(), HttpStatus.OK);
	}

	public  ResponseEntity<Object> errorResponse(String message, Exception exMessage) {
		LinkedHashMap<String, Object> apiResponse = new LinkedHashMap<>();
		apiResponse.put(MESSAGE, message);
		apiResponse.put(EXCEPTION, exMessage.getCause().getMessage());
		apiResponse.put(CODE, HttpStatus.BAD_REQUEST.value());
		apiResponse.put(STATUS, Boolean.FALSE);
		return new ResponseEntity<Object>(apiResponse, new HttpHeaders(), HttpStatus.BAD_REQUEST);
	}
}
