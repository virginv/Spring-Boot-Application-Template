package io.github.anantharajuc.sbtest.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import io.github.anantharajuc.sbtest.repository.BuiltWithRepository;
import lombok.extern.log4j.Log4j2;

@Controller
@RequestMapping("/bw")
@Log4j2
public class BuiltWithController 
{
	@Autowired
	BuiltWithRepository builtWithRepository;

	@GetMapping("/tech-stack")
	public String builtWith(Model model, @RequestParam(defaultValue="0") int page)
	{
		if (page < 0)
		{
			throw new IllegalArgumentException("Page index must not be less than zero");
		}

		model.addAttribute("data", builtWithRepository.findAll(PageRequest.of(page, 5)));
		log.debug("BuiltWith model: {}", model);
		return "built_with";
	}
}
