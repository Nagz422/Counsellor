package in.chakrisit.services;

import java.util.List;

import in.chakrisit.dto.EnqFilterRequestDto;
import in.chakrisit.dto.EnquiryDto;
import in.chakrisit.entity.Course;
import in.chakrisit.entity.Enquiry;

public interface EnquiryService {
	
		public List<Course> getCourses();

		//Only for insert
		public boolean insertEnquiry(EnquiryDto enquiryDto, Integer counsellorId);
		
		public List<Enquiry> getAllEnquiries(Integer counsellorId);
		
		public List<Enquiry> getEnquiresWithFilter(EnqFilterRequestDto filterDto,Integer counsellorId);
		
		public Enquiry getEnquiry(Integer enqId);
		
		//only for update
		public boolean updateEnquiry(Enquiry enquiry);
		
		
		//Insert and update
		//public boolean upsertEnquiry(Enquiry enquiry, Integer counsellorId);
}
