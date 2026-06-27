package com.example.trading.service;

import com.example.trading.entity.Trader;

import antlr.collections.List;
import java.util.*;

public interface TraderService {

	
	Trader registerTrader(Trader trader);
	
	java.util.List<Trader> getAllTraders();
	
	Trader getTraderByEmail(String email);
	
	Trader updateName(String email,String name);
	
	Trader addBalance(String email,Double balance);
	
}
