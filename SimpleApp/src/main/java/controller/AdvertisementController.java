package controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import model.Advertisement;

@Controller
public class AdvertisementController {
	
	@RequestMapping("/getdetails")
	public String getAdvertisementpage(@ModelAttribute("advertisement")Advertisement aobj)
	{
		return "advertisement";
	}
	
	@RequestMapping("/display")
	public String displayAdvertisementDetails(@ModelAttribute("advertisement")Advertisement aobj)
	{
		return "success";
	}
}
