package com.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

//Provide necessary Annotation wherever necessary
@Entity
@Table
@Getter
@Setter
@AllArgsConstructor
public class Module {
	
   // Provide necessary Annotation
	@Id
	@Column
   private String moduleId;
	
	@Column
   private String moduleName;
	
	@Column
   private double moduleFee;
	
	@Column
   private int duration;
	
	@Column
   private String difficultyLevel;

   public Module()
   {
     super();
   }

 }
