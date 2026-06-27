package com.example.trading.serviceImpl;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.time.LocalDateTime;


import org.springframework.stereotype.Service;

import com.example.trading.entity.Trader;
import com.example.trading.exception.ResourceNotFoundException;
import com.example.trading.repository.TraderRepository;
import com.example.trading.service.TraderService;

@Service
public class TraderServiceImpl implements TraderService{

	
	private static final Logger log=LoggerFactory.getLogger(TraderServiceImpl.class);
	
	private final TraderRepository traderRepository;
	
	public TraderServiceImpl(TraderRepository traderRepository) {
		this.traderRepository=traderRepository;
	}
	
	
	
	@Override
	public Trader registerTrader(Trader trader) {
		trader.setCreatedAt(LocalDateTime.now());
		trader.setUpdatedAt(null);
		log.info("Registering trader {}",trader.getEmail() );
		return traderRepository.save(trader);
	}

	@Override
	public java.util.List<Trader> getAllTraders() {
		
		return traderRepository.findAll()
				.stream()
				.sorted((a,b)->a.getId().compareTo(b.getId()))
				.toList();
	}

	@Override
	public Trader getTraderByEmail(String email) {
		
		return traderRepository.findByEmail(email)
			.orElseThrow(() -> new ResourceNotFoundException("trader not found"));
	}

	@Override
	public Trader updateName(String email, String name) {
		Trader trader=getTraderByEmail(email);
		trader.setName(name);
		trader.setUpdatedAt(LocalDateTime.now());
		
		return traderRepository.save(trader);
	}

	@Override
	public Trader addBalance(String email, Double amount) {
		Trader trader=getTraderByEmail(email);
		trader.setBalance(trader.getBalance() +amount);
		trader.setUpdatedAt(LocalDateTime.now());
		return traderRepository.save(trader);
	}

}
