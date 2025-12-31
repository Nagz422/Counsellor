package in.chakrisit.services.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.chakrisit.entity.Course;
import in.chakrisit.repo.CourseRepo;
import in.chakrisit.services.CourseService;

@Service
public class CourseServiceImple implements CourseService{

	@Autowired
	private CourseRepo courseRepo;
	
	@Override
	public List<Course> getCourses() {
		// TODO Auto-generated method stub
		return courseRepo.findAll();
	}

}
