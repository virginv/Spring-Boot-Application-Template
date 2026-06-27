package io.github.anantharajuc.sbtest.util;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import io.github.anantharajuc.sbtest.exception.ResourceNotFoundException;

@Service
public class ResourceLookupService
{
	public <T, ID> T findByIdOrThrow(JpaRepository<T, ID> repository, ID id, String resourceName)
	{
		return repository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException(resourceName, "id", id));
	}
}
