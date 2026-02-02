package com.practice.configClient.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MsgController {
	
	@Value("${message}")
	private String msg;
	
	@GetMapping("/getMsg")
	public String getMsg() {
		return msg;
	}

}
