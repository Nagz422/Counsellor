package in.chakrisit.services.impl;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.chakrisit.dto.DashboardResponseDto;
import in.chakrisit.entity.Counsellor;
import in.chakrisit.entity.Enquiry;
import in.chakrisit.repo.CounsellorRepo;
import in.chakrisit.repo.EnquiryRepo;
import in.chakrisit.services.CounsellorService;

@Service
public class CounsellorServiceImpl implements CounsellorService	{

	@Autowired
	private CounsellorRepo counsellorRepo;
	
	@Autowired
	private EnquiryRepo enqRepo;
	
	@Override
	public Counsellor login(String email, String pwd) {
		// TODO Auto-generated method stub
		return counsellorRepo.findByEmailAndPwd(email, pwd);
	}

	@Override
	public boolean register(Counsellor counsellor) {
		// TODO Auto-generated method stub
		Counsellor savedCounsellor = counsellorRepo.save(counsellor);
		return savedCounsellor.getCounsellorId()!=null;
	}

	@Override
	public DashboardResponseDto getDashboardInfo(Integer counsellorId) {
		// TODO Auto-generated method stub
		List<Enquiry> enqsList = enqRepo.findByCounsellorCounsellorId(counsellorId);
		int totalCnt = enqsList.size();
		
		/*
		 * int openCnt = enqsList.stream() .filter(e->e.getEnqStatus().equals("OPEN"))
		 * .collect(Collectors.toList()) .size();
		 * 
		 * int lostCnt = enqsList.stream() .filter(e->e.getEnqStatus().equals("LOST"))
		 * .collect(Collectors.toList()) .size();
		 * 
		 * int enrolledCnt = enqsList.stream()
		 * .filter(e->e.getEnqStatus().equals("ENROLLED")) .collect(Collectors.toList())
		 * .size();
		 */
		
		Map<String, Long> statusWiseCnt = enqsList.stream()
										.collect(Collectors.groupingBy(Enquiry::getEnqStatus, Collectors.counting()));
		
		int openCnt = statusWiseCnt.getOrDefault("OPEN", (long) 00).intValue();
		int lostCnt = statusWiseCnt.getOrDefault("LOST", (long) 00).intValue();
		int enrolledCnt = statusWiseCnt.getOrDefault("ENROLLED", (long) 00).intValue();
		
		DashboardResponseDto responseDto = new DashboardResponseDto();
		responseDto.setTotalEnqs(totalCnt);
		responseDto.setOpenEnqs(openCnt);
		responseDto.setLostEnqs(lostCnt);
		responseDto.setEnrolledEnqs(enrolledCnt);
		return responseDto;
	}

}
