package com.dms.controller;

import java.util.List;

import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

public class Testing {
	public static void main(String[] args) {
	 
	 RestTemplate restTemplate = new RestTemplate();

	 HttpHeaders headers = new HttpHeaders();
	 headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
	 
	 MultiValueMap<String, String> map = new LinkedMultiValueMap<>();
	 map.add("ListType","F");
	
	 map.add("ListingDate","10-10-2023");
	 map.add("BenchId","5190");

	 HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(map, headers);

	 ResponseEntity<Object> response =
	     restTemplate.exchange("http://122.176.71.134/CCMSAPI/API/DisplayBoard/GEtListedCaseTypeBenchWise",
	                           HttpMethod.POST,
	                           entity,
	                           Object.class);
	 List<Object> mv=(List<Object>) response.getBody();
	 
	 System.out.println(mv.get(0));
 }
}
