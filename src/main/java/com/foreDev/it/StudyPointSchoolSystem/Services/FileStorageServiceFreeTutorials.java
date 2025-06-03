/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.io.File;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.util.Objects;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialFreeVideo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.TutorialFreeVideoRepository;

/**
 * 
 */
@Service
public class FileStorageServiceFreeTutorials {
	
	@Autowired
	private TutorialFreeVideoRepository tutorialVideoRepository;
	 
	
	public void handleMecBMTheory2(MultipartFile fileToSave, double amount, String courseName, String location) throws IOException {
		
		System.out.println("step 1 seen service");
		final String STORAGE_DIRECTORY = "C:\\Users\\user\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\mechanicalN2\\Boiler Maker Trade Theory\\free tutorials";
		System.out.println("step 1 seen service  maing sure");

		// TODO Auto-generated method stub
		if(fileToSave == null ) {
			System.out.println("step 1 seen service   is seen as null");

			throw new NullPointerException("fileToSave is null");
		}
		System.out.println("step    nmber  3");

		var targetFile = new File( STORAGE_DIRECTORY + File.separator + fileToSave.getOriginalFilename());
		System.out.println("step number   4");

		if(!Objects.equals(targetFile.getParent(), STORAGE_DIRECTORY)) {
			System.out.println("step number    5");

			throw new SecurityException("Unsupported Filename");
		}
		System.out.println("step number   6");

		Files.copy(fileToSave.getInputStream(), targetFile.toPath(),StandardCopyOption.REPLACE_EXISTING);
		
		System.out.println("step number  7");

		// Save file metadata to the database
		
		TutorialFreeVideo video = new TutorialFreeVideo();
		video.setCourseName(courseName);
		video.setFileName(fileToSave.getOriginalFilename());
		video.setAmount(amount);
		video.setFilePath(targetFile.getPath());
		video.setLocation(location);
		tutorialVideoRepository.save(video);
		System.out.println("all video meta data saved");

	}
	
}
