package com.example.demo.repository.finance;

import java.math.BigDecimal;

public interface BudgetRecrutementSuiviProjection {
	Integer getId();
	String getReference();
	String getPoste();
	Integer getAnnee();
	Integer getEffectif();
	BigDecimal getBudgetPrev();
	BigDecimal getCoutReel();
	String getStatut();
}
