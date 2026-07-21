package com.rg.msa1.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Builder
@Entity(name = "teams")
//@Entity
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Setter
public class Team {
    @Id @GeneratedValue
    private Long id;
    private String name;
    private String address;
    
    public Team(Long id) {
    	this.id = id;
    }
    
    public Team(Long id, String name) {
    	this.id = id;
    	this.name = name;
    }
    
    public Team(Long id, String name, String address) {
    	this.id = id;
    	this.name = name;
    	this.address = address;
    }
    
    
}
