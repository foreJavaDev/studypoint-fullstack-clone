package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.io.File;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialFreeVideo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.TutorialFreeVideoRepository;


@Service
public class FreeCourseTutorials {
	
	@Autowired
	private TutorialFreeVideoRepository tutorialFreeVideoRepository;
	
	   private final String STORAGE_DIRECTORY = "C:\\Users\\user\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\mechanicalN2\\Boiler Maker Trade Theory\\free tutorials";
	    
	   public List<TutorialFreeVideo> fetchVideosFromDatabase() {
	        // Fetch all videos for a specific course or location
	        return tutorialFreeVideoRepository.findAll().stream()
	            .filter(video -> new File(video.getFilePath()).exists()) // Ensure file exists
	            .collect(Collectors.toList());
	    }
	   
	   
	   
//	   
//	   private static final Logger logger = LoggerFactory.getLogger(FreeCourseTutorials.class);
//       
//       public List<TutorialFreeVideo> fetchVideosFromDatabase() {
//           List<TutorialFreeVideo> videos = tutorialFreeVideoRepository.findAll();
//           logger.info("Fetched {} videos from database", videos.size());
//           return videos.stream()
//               .filter(video -> {
//                   boolean exists = new File(video.getFilePath()).exists();
//                   if (!exists) {
//                       logger.warn("Video file not found: {}", video.getFilePath());
//                   }
//                   return exists;
//               })
//               .collect(Collectors.toList());
//       }
//       
       
       
	   public File getVideoFile(String fileName) {
		   System.out.println(" the method has been reached");
		    File file = new File(STORAGE_DIRECTORY + File.separator + fileName);
		    System.out.println("Looking for file at: " + file.getAbsolutePath()); // Debug line
		    
		    if (!file.exists()) {
		        System.err.println("File not found: " + file.getAbsolutePath());
		        System.out.println("file isn't existing");
		        throw new IllegalArgumentException("File not found in storage: " + fileName);
		    }
		    if (!file.isFile()) {
		    	System.out.println("file is not file");
		        System.err.println("Path is not a file: " + file.getAbsolutePath());
		        throw new IllegalArgumentException("Path is not a file: " + fileName);
		    }
		    System.out.println("file is returned");
		    
		    return file;
		}
	   
	   
//	    public File getVideoFile(String fileName) {
//	        File file = new File(STORAGE_DIRECTORY + File.separator + fileName);
//	        if (file.exists() && file.isFile()) {
//	            return file;
//	        } else {
//	            throw new IllegalArgumentException("File not found in storage: " + fileName);
//	        }
//	    }
//	 
	   
	    public String getStorageDirectory() {
	        return "C:\\Users\\user\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\mechanicalN2\\Boiler Maker Trade Theory\\free tutorials";
	    }   

}
