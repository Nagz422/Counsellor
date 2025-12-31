package in.chakrisit.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class EnquiryDto {
	
	private Integer enqId;
	private String stuName;
	private String stuPhono;
	private String classMode;
	private String enqStatus;
	private Integer courseId;
}
