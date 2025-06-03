package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;

@Repository
public interface TutorialVideoRepository extends JpaRepository<TutorialVideo, Long> {

    // Basic video access methods
    Optional<TutorialVideo> findByFileName(String fileName);
    List<TutorialVideo> findByCourseName(String courseName);
    List<TutorialVideo> findByLocation(String location);
    
    // Course-level video access
    List<TutorialVideo> findByCourseNameAndLocation(String courseName, String location);
    
    @Query("SELECT v FROM TutorialVideo v WHERE v.courseName = :courseName AND v.location = :location AND v.fileName = :fileName")
    Optional<TutorialVideo> findByCourseLocationAndFileName(
        @Param("courseName") String courseName,
        @Param("location") String location,
        @Param("fileName") String fileName);
    
    // Course catalog methods
    @Query("SELECT DISTINCT v.courseName FROM TutorialVideo v ORDER BY v.courseName")
    List<String> findAllDistinctCourseNames();
    
    @Query("SELECT DISTINCT v.location FROM TutorialVideo v WHERE v.courseName = :courseName ORDER BY v.location")
    List<String> findDistinctLocationsByCourseName(@Param("courseName") String courseName);

//    // Price-related methods using Spring Data style with Top and Pageable
//    List<TutorialVideo> findTopByCourseNameAndLocationOrderByPriceAsc(String courseName, String location); // For Min Price
//    List<TutorialVideo> findTopByCourseNameAndLocationOrderByPriceDesc(String courseName, String location); // For Max Price

    @Query("SELECT AVG(v.amount) FROM TutorialVideo v WHERE v.courseName = :courseName AND v.location = :level")
    BigDecimal findAverageCoursePriceByCourseAndLevel(
        @Param("courseName") String courseName,
        @Param("level") String level);

    @Query("SELECT v.amount FROM TutorialVideo v WHERE v.courseName = :courseName AND v.location = :level")
    List<BigDecimal> findStandardCoursePriceByCourseAndLevel(
        @Param("courseName") String courseName,
        @Param("level") String level); // Use PageRequest.of(0,1) to get one result
    
//    // Bulk price check
//    @Query("SELECT DISTINCT v.price FROM TutorialVideo v WHERE v.courseName = :courseName AND v.location = :level")
//    List<BigDecimal> findAllCoursePricesByCourseAndLevel(
//        @Param("courseName") String courseName, 
//        @Param("level") String level);
}
