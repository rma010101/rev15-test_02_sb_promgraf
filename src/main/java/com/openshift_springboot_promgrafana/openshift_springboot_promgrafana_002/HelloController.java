package com.openshift_springboot_promgrafana.openshift_springboot_promgrafana_002;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

	@GetMapping("/hello")
	public String sayHello() {
		return "Hello, this is my 2nd app using Prometheus and Grafana!";
	}

}
