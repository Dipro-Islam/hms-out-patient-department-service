package com.egen.hsms.security.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class SharedResponse {

    private int status;
    private String message = "";
    private boolean valid;
    private Object response;
    private Integer totalPages;
    private Long totalRecords;

    public static final SharedResponse OK = new SharedResponse(Boolean.TRUE, HttpStatus.OK.value(),
            HttpStatus.OK.getReasonPhrase());
    public static final SharedResponse NOT_FOUND = new SharedResponse(Boolean.FALSE, HttpStatus.NOT_FOUND.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase());
    public static final SharedResponse SERVICE_UNAVAILABLE = new SharedResponse(Boolean.FALSE, HttpStatus.SERVICE_UNAVAILABLE.value(),
            HttpStatus.NOT_FOUND.getReasonPhrase());
    public static final SharedResponse FORBIDDER = new SharedResponse(Boolean.FALSE, HttpStatus.FORBIDDEN.value(),
            HttpStatus.FORBIDDEN.getReasonPhrase());
    public static final SharedResponse INTERNAL_SERVER_ERROR = new SharedResponse(Boolean.FALSE,
            HttpStatus.INTERNAL_SERVER_ERROR.value(), HttpStatus.INTERNAL_SERVER_ERROR.getReasonPhrase());
    public static final SharedResponse BAD_REQUEST = new SharedResponse(Boolean.FALSE,
            HttpStatus.BAD_REQUEST.value(), HttpStatus.BAD_REQUEST.getReasonPhrase());
    public static final SharedResponse CONFLICT = new SharedResponse(Boolean.FALSE,
            HttpStatus.CONFLICT.value(), HttpStatus.CONFLICT.getReasonPhrase());


    public SharedResponse(boolean valid, int status, String message) {
        this.valid = valid;
        this.status = status;
        this.message = message;
    }

    public SharedResponse(SharedResponse sharedResponse, Object response) {
        this.valid = sharedResponse.isValid();
        this.status = sharedResponse.getStatus();
        this.message = sharedResponse.getMessage();
        this.response = response;
    }

    public SharedResponse(SharedResponse sharedResponse, Object response, Integer totalPages) {
        this.valid = sharedResponse.isValid();
        this.status = sharedResponse.getStatus();
        this.message = sharedResponse.getMessage();
        this.response = response;
        this.totalPages = totalPages;
    }


    public SharedResponse() {
    }

    public String getMessage() {
        return message;
    }

    public SharedResponse setMessage(String message) {
        this.message = message;
        return this;
    }

    public boolean isValid() {
        return valid;
    }

    public SharedResponse setValid(boolean valid) {
        this.valid = valid;
        return this;
    }

    public Object getResponse() {
        return response;
    }

    public SharedResponse setResponse(Object response) {
        this.response = response;
        return this;
    }

    public Integer getTotalPages() {
        return totalPages;
    }

    public SharedResponse setTotalPages(Integer totalPages) {
        this.totalPages = totalPages;
        return this;
    }

    public int getStatus() {
        return status;
    }

    public SharedResponse setStatus(int status) {
        this.status = status;
        return this;
    }


    public Long getTotalRecords() {
		return totalRecords;
	}

	public SharedResponse setTotalRecords(Long totalRecords) {
		this.totalRecords = totalRecords;
		return this;
	}

	@Override
    public String toString() {
        final StringBuilder sb = new StringBuilder("SharedResponse{");
        sb.append("message='").append(message).append('\'');
        sb.append(", valid=").append(valid);
        sb.append(", response=").append(response);
        sb.append(", totalPages=").append(totalPages);
        sb.append('}');
        return sb.toString();
    }
}
