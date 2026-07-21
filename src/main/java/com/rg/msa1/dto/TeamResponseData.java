package com.rg.msa1.dto;

import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Builder
@Data
@Getter
@Setter
public class TeamResponseData {
	  private Long teamId;
	  private String name;
	  private String address;
}
