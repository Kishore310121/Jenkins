package com;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/jenkins")
public class JenkinsController {
	@GetMapping(value="/pro")
	public String GetWord() {
		return "hello-Jenkins";
	}
}
