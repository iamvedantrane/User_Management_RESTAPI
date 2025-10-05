package com.DTO;

import javax.validation.constraints.Email;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class RegisterUserDTO {
	@NotBlank(message = "Username should NOT Blank ")
	private String uname;

	@NotBlank
	@Size(min = 8, max = 16, message = "Password must be between 8 and 16 characters")
	@Pattern(regexp = "^(?=.*[A-Z])(?=.*[0-9])(?=.*[@$!%*?&])[A-Za-z0-9@$!%*?&]{8,16}$", message = "Password must have at least one uppercase letter, one number, and one special character (@$!%*?&)")
	private String upassword;
	@Email
	@NotBlank
	private String uemail;
	@Min(value = 18, message = "Age must be at least 18")
	@NotNull
	private Integer age;
}
