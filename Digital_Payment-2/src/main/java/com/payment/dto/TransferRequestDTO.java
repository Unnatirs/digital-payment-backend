package com.payment.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class TransferRequestDTO {
	 	@NotBlank(message = "From account is required")
	    private String fromAccount;

	    @NotBlank(message = "To account is required")
	    private String toAccount;

	    @NotNull(message = "Amount is required")
	    @Positive(message = "Transfer amount must be greater than 0")
	    private BigDecimal amount;

		public TransferRequestDTO() {
			
		}

		public String getFromAccount() {
			return fromAccount;
		}

		public void setFromAccount(String fromAccount) {
			this.fromAccount = fromAccount;
		}

		public String getToAccount() {
			return toAccount;
		}

		public void setToAccount(String toAccount) {
			this.toAccount = toAccount;
		}

		public BigDecimal getAmount() {
			return amount;
		}

		public void setAmount(BigDecimal amount) {
			this.amount = amount;
		}
	    

}
