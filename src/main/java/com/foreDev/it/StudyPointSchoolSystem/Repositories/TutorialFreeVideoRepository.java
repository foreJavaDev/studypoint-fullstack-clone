/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialFreeVideo;

/**
 * 
 */

@Repository
public interface TutorialFreeVideoRepository extends JpaRepository<TutorialFreeVideo, Long> {

}
