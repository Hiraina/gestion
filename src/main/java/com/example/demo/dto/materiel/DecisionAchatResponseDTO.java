package com.example.demo.dto.materiel;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record DecisionAchatResponseDTO(boolean success, String bonCommande, String message) {
	public static DecisionAchatResponseDTO succes(String bonCommande) {
		return new DecisionAchatResponseDTO(true, bonCommande == null || bonCommande.isBlank() ? null : bonCommande, null);
	}

	public static DecisionAchatResponseDTO erreur(String message) {
		return new DecisionAchatResponseDTO(false, null, message);
	}
}
