package io.github.anantharajuc.sbtest.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import io.github.anantharajuc.sbtest.util.ViewConstants;

@Controller
@RequestMapping("/view")
public class ViewsController 
{
	@ModelAttribute
	public void addCommonAttributes(Model model)
	{
		model.addAttribute(ViewConstants.APP_NAME_ATTRIBUTE, ViewConstants.APP_NAME_VALUE);
	}

	@RequestMapping("/bootstrap")
	public String Bootstrap(Model model)
	{
		return "Bootstrap-View";
	}
	
	@RequestMapping("/angular")
	public String Angular(Model model)
	{
		return "Angular-View";
	}
	
	@RequestMapping("/material-design")
	public String MaterialDesign(Model model)
	{
		return "Material-Design-View";
	}
}
