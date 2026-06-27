package io.github.anantharajuc.sbtest.model;

import javax.persistence.Entity;
import javax.persistence.EntityListeners;
import javax.persistence.Table;
import javax.validation.constraints.NotBlank;

import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "built_with")
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor
public class BuiltWith extends BaseEntity
{
	private static final long serialVersionUID = 1L;

	@NotBlank
	private String name;
	
	private String version;
	private String description;
	private String link;

	public BuiltWith(@NotBlank String name, String version, String description, String link)
	{
		this.name = name;
		this.version = version;
		this.description = description;
		this.link = link;
	}

	@Override
	public String toString() 
	{
		return "BuiltWith [id=" + getId() + ", "
						+ "name=" + name + ", "
						+ "version=" + version + ", "
						+ "description=" + description + ", "
						+ "link=" + link + ", "
						+ "createdAt=" + getCreatedAt() + ", "
						+ "updatedAt=" + getUpdatedAt() + "]";
	}
}
