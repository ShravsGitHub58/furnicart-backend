package com.furnicart.exception;

import java.time.LocalDateTime;
import java.util.Map;

public class ApiError {
	
	
	 private LocalDateTime timestamp;
	    private int status;
	    private String error;      // short message like "Product not found"
	    private String path;       // which URL failed
	    private Map<String, String> validationErrors; // field -> error message (for @Valid)
		public LocalDateTime getTimestamp() {
			return timestamp;
		}
		public void setTimestamp(LocalDateTime timestamp) {
			this.timestamp = timestamp;
		}
		public int getStatus() {
			return status;
		}
		public void setStatus(int status) {
			this.status = status;
		}
		public String getError() {
			return error;
		}
		public void setError(String error) {
			this.error = error;
		}
		public String getPath() {
			return path;
		}
		public void setPath(String path) {
			this.path = path;
		}
		public Map<String, String> getValidationErrors() {
			return validationErrors;
		}
		public void setValidationErrors(Map<String, String> validationErrors) {
			this.validationErrors = validationErrors;
		}
		public ApiError(LocalDateTime timestamp, int status, String error, String path,
				Map<String, String> validationErrors) {
			super();
			this.timestamp = timestamp;
			this.status = status;
			this.error = error;
			this.path = path;
			this.validationErrors = validationErrors;
		}
		public ApiError() {
			super();
			// TODO Auto-generated constructor stub
		}
	    
	    

}
