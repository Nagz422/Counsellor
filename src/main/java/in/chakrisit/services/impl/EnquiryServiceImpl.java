package in.chakrisit.services.impl;

import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Service;

import in.chakrisit.dto.EnqFilterRequestDto;
import in.chakrisit.dto.EnquiryDto;
import in.chakrisit.entity.Counsellor;
import in.chakrisit.entity.Course;
import in.chakrisit.entity.Enquiry;
import in.chakrisit.repo.CounsellorRepo;
import in.chakrisit.repo.CourseRepo;
import in.chakrisit.repo.EnquiryRepo;
import in.chakrisit.services.EnquiryService;

@Service
public class EnquiryServiceImpl implements EnquiryService {

	@Autowired
	private EnquiryRepo enqRepo;
	
	@Autowired
	private CounsellorRepo counsellorRepo;
	
	@Autowired
	private CourseRepo courseRepo;
	
	@Override
	public boolean insertEnquiry(EnquiryDto enquirydto, Integer counsellorId) {
		// TODO Auto-generated method stub
		Counsellor consoller = counsellorRepo.findById(counsellorId).orElseThrow();
		
		Course course = courseRepo.findById(enquirydto.getCourseId()).orElseThrow();
		
		Enquiry enq = new Enquiry();
		
		//copy dto obj data into entity obj
		BeanUtils.copyProperties(enquirydto, enq);
		
		// association mapping
		enq.setCourse(course);
		
		enq.setCounsellor(consoller); 
		
		Enquiry savedEnq = enqRepo.save(enq);
		
		return savedEnq.getEnqId()!=null;
	}

	@Override
	public List<Enquiry> getAllEnquiries(Integer counsellorId) {
		// TODO Auto-generated method stub
		return enqRepo.findByCounsellorCounsellorId(counsellorId);
	}

	@Override
	public List<Enquiry> getEnquiresWithFilter(EnqFilterRequestDto filterDto, Integer counsellorId) {
		// TODO Auto-generated method stub
		//QBE implementation (Query by example for Dynamic Query preparation)
		
		Counsellor counsellor = counsellorRepo.findById(counsellorId).orElseThrow();
		
		Enquiry enq = new Enquiry();
		enq.setCounsellor(counsellor);
		
		if(filterDto.getClassMode()!=null && !"".equals(filterDto.getClassMode())) {
			enq.setClassMode(filterDto.getClassMode());
		}
		if(filterDto.getCourseId()!=null && filterDto.getCourseId()>0) {
			Course course = courseRepo.findById(filterDto.getCourseId()).orElseThrow();
			enq.setCourse(course);
		}
		if(filterDto.getEnqStatus()!=null && !"".equals(filterDto.getEnqStatus())) {
			enq.setEnqStatus(filterDto.getEnqStatus());
		}
		
		return enqRepo.findAll(Example.of(enq));
		
	}

	@Override
	public Enquiry getEnquiry(Integer enqId) {
		// TODO Auto-generated method stub
		return enqRepo.findById(enqId).orElseThrow();
	}

	@Override
	public boolean updateEnquiry(Enquiry enquiry) {
		// TODO Auto-generated method stub
		enqRepo.save(enquiry);
		
		return false;
	}

	@Override
	public List<Course> getCourses() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
	}

}
