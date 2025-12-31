package in.chakrisit.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import in.chakrisit.entity.Enquiry;

public interface EnquiryRepo extends JpaRepository<Enquiry, Integer>{
	
	//select * from enqury_tbl where counsellor_id = ?
	public List<Enquiry> findByCounsellorCounsellorId(Integer counsellorId);
}
