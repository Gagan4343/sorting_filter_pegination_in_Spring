package com.SFP.spring_SFP.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.SFP.spring_SFP.model.Employees;
import com.SFP.spring_SFP.repository.EmployeeRepository;

@RestController
@RequestMapping("/Employees")
public class EmpController {

	@Autowired
	EmployeeRepository employeeRepository;
	@PostMapping
	public String insert(@RequestBody List<Employees> list) {
		List<Employees> l=employeeRepository.saveAll(list);
		return "data inserted";
	}
	@GetMapping("/feild")
	public List<Employees> sortbyname(@RequestParam String feild) {
	 return employeeRepository.findAll(Sort.by(feild).ascending());
	}
//	@GetMapping("/f")
//	public Page<Employees> filter(@RequestParam int pagenumber,@RequestParam int pagesize,@RequestParam String feild) {
//		Pageable pageable=PageRequest.of(pagenumber, pagesize, Sort.by(feild).ascending());
//		Page<Employees> p  =employeeRepository.findAll(pageable);
//		return p;
//	}
	@GetMapping("/f")
	public boolean filter(@RequestParam(defaultValue = 0) int pagenumber,@RequestParam(defaultValue = 2) int pagesize,@RequestParam String feild) {
		Pageable pageable=PageRequest.of(pagenumber, pagesize, Sort.by(feild).ascending());
		Page<Employees> p  =employeeRepository.findAll(pageable);
//		 return p.getNumberOfElements();
//		return p.hasNext();		
//		return p.hasPrevious();
//		return p.isEmpty();
//		return p.isFirst();
		
	}
}
