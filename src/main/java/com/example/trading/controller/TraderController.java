package com.example.trading.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.trading.dto.TraderAddBalanceDTO;
import com.example.trading.dto.TraderRegisterDTO;
import com.example.trading.dto.TraderUpdateNameDTO;
import com.example.trading.entity.Trader;
import com.example.trading.repository.TraderRepository;
import com.example.trading.service.TraderService;

@RestController
@RequestMapping("/trading/traders")
public class TraderController {

	private TraderService traderService;
	private TraderRepository traderRepository;
	
	public TraderController(TraderRepository traderRepository,TraderService traderService) {
		this.traderRepository=traderRepository;
		this.traderService=traderService;
		
	}
	
	@PostMapping("/register")
	public ResponseEntity<?> register(@Valid @RequestBody TraderRegisterDTO Dto){
		
		if(traderRepository.existsByEmail(Dto.getEmail())) {
			return ResponseEntity.badRequest().build();
		}
		
		Trader trader=new Trader();
		trader.setName(Dto.getName());
		trader.setEmail(Dto.getEmail());
		trader.setBalance(Dto.getBalance());
		
		return new ResponseEntity<>(traderService.registerTrader(trader),HttpStatus.CREATED);
	
	}
	
	@GetMapping("/all")
	public List<Trader> getAll(){
		return traderService.getAllTraders();
		
	}
	
	@GetMapping
	public Trader getByEmail(@RequestParam String email) {
		return traderService.getTraderByEmail(email);
	}
	
	@PutMapping
	public Trader updateName(@Valid @RequestBody TraderUpdateNameDTO dto) {
		return traderService.updateName(dto.getEmail(),dto.getName());
		
	}
	
	@PutMapping("/add")
	public Trader addBalance(@Valid @RequestBody TraderAddBalanceDTO dto) {
		return traderService.addBalance(dto.getEmail(),dto.getAmount());
		
	}
	
	
}
