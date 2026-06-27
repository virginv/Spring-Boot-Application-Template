package io.github.anantharajuc.sbtest.model;

import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;
import javax.validation.constraints.Min;
import javax.validation.constraints.Max;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "person")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
public class Person extends BaseEntity
{
	private static final long serialVersionUID = 1L;
	
	@NotBlank
	@Size(min = 1, max = 255)
    private String name;
	@Size(max = 10)
	@Pattern(regexp = "^(male|female|other)?$", message = "Gender must be 'male', 'female', or 'other'")
	private String gender;
	@Min(0)
	@Max(150)
	private int age;
}
