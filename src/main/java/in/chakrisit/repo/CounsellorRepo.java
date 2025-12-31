package in.chakrisit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.chakrisit.entity.Counsellor;

public interface CounsellorRepo extends JpaRepository<Counsellor, Integer>{
	
	//select * from tbl_name where email=? and pwd=?;
	public Counsellor findByEmailAndPwd(String email, String pwd);
}
