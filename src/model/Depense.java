package com.groupe14.depenses.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record Depense(int id, String libelle, String categorie, BigDecimal montant, LocalDate date) {}
