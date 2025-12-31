package in.chakrisit.services;

import in.chakrisit.dto.DashboardResponseDto;
import in.chakrisit.entity.Counsellor;

public interface CounsellorService {
	
	public Counsellor login(String email, String pwd);
	
	public boolean register(Counsellor counsellor);
	
	public DashboardResponseDto getDashboardInfo(Integer counsellorId);
}
