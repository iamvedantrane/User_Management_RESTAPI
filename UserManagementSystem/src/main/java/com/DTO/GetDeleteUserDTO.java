package com.DTO;

import javax.validation.constraints.NotNull;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Setter
@Getter
@ToString
public class GetDeleteUserDTO {
	@NotNull
	private Integer uid;
}
