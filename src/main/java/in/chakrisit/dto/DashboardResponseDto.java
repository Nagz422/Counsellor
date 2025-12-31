package in.chakrisit.dto;

import lombok.Data;

@Data
public class DashboardResponseDto {
	
	private Integer totalEnqs;
	private Integer openEnqs;
	private Integer enrolledEnqs;
	private Integer lostEnqs;
}
