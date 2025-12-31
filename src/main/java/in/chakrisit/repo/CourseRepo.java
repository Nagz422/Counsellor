package in.chakrisit.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import in.chakrisit.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer>{

}
