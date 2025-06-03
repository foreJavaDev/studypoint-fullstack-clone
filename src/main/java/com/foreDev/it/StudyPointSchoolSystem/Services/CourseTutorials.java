/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Services;

import java.io.File;


import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.PaymentRepo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.TutorialVideoRepository;



@Service
public class CourseTutorials {
    
    @Autowired
    private TutorialVideoRepository tutorialVideoRepository;
    
    @Autowired
    private PaymentRepo paymentRepo;

    // Updated to use dynamic paths based on course and level
 // Updated to use dynamic paths based on course and level

    public String getStorageDirectory(String courseName, String level) {
        System.out.println("=== GET STORAGE DIRECTORY DEBUG ===");
        System.out.println("Input courseName: '" + courseName + "'");
        System.out.println("Input level: '" + level + "'");
        
        // Current path construction
        String basePath = "C:\\Users\\user\\Desktop\\STORAGE\\Mechanical Engineering\\Boiler Maker Trade\\";
        String fullPath = basePath + level + "\\" + courseName + "\\paid tutorials";
        
        System.out.println("Constructed path: '" + fullPath + "'");
        
        // Check if this path exists
        File pathFile = new File(fullPath);
        System.out.println("Path exists: " + pathFile.exists());
        System.out.println("Path is directory: " + pathFile.isDirectory());
        
        // If path doesn't exist, let's try to find what does exist
        if (!pathFile.exists()) {
            System.out.println("Path doesn't exist. Let's check what's available...");
            
            // Check base path
            File baseDir = new File(basePath);
            if (baseDir.exists()) {
                System.out.println("Base directory contents:");
                File[] baseContents = baseDir.listFiles();
                if (baseContents != null) {
                    for (File f : baseContents) {
                        System.out.println("  - " + f.getName() + " (isDir: " + f.isDirectory() + ")");
                    }
                }
                
                // Check level directory
                File levelDir = new File(basePath + level);
                if (levelDir.exists()) {
                    System.out.println("Level directory '" + level + "' contents:");
                    File[] levelContents = levelDir.listFiles();
                    if (levelContents != null) {
                        for (File f : levelContents) {
                            System.out.println("  - " + f.getName() + " (isDir: " + f.isDirectory() + ")");
                        }
                    }
                } else {
                    System.out.println("Level directory '" + level + "' does not exist");
                    
                    // Try to find similar level directories
                    File[] possibleLevels = baseDir.listFiles((dir, name) -> 
                        name.toLowerCase().contains(level.toLowerCase()) || 
                        level.toLowerCase().contains(name.toLowerCase())
                    );
                    if (possibleLevels != null && possibleLevels.length > 0) {
                        System.out.println("Possible level matches:");
                        for (File f : possibleLevels) {
                            System.out.println("  - " + f.getName());
                        }
                    }
                }
            } else {
                System.out.println("ERROR: Base directory does not exist: " + basePath);
            }
        }
        
        return fullPath;
    }
    
    public List<TutorialVideo> fetchVideosByCourseAndFolder(String courseName, String folderPath) {
        return tutorialVideoRepository.findByCourseNameAndLocation(courseName, folderPath)
            .stream()
            .filter(video -> new File(video.getFilePath()).exists())
            .collect(Collectors.toList());
    }

    public boolean isVideoInCourseFolder(String fileName, String folderPath) {
        Optional<TutorialVideo> video = tutorialVideoRepository.findByFileName(fileName);
        return video.isPresent() && 
               video.get().getLocation().equals(folderPath) &&
               new File(video.get().getFilePath()).exists();
    }
    
    public File getVideoFile(String fileName, String courseFolder) {
        Optional<TutorialVideo> video = tutorialVideoRepository.findByFileName(fileName);
        if (video.isPresent() && video.get().getLocation().equals(courseFolder)) {
            File file = new File(video.get().getFilePath());
            if (file.exists() && file.isFile()) {
                return file;
            }
        }
        throw new IllegalArgumentException("File not found or access denied: " + fileName);
    }
    
    // Kept for backward compatibility
    public List<TutorialVideo> fetchVideosFromDatabase() {
        return tutorialVideoRepository.findAll()
            .stream()
            .filter(video -> new File(video.getFilePath()).exists())
            .collect(Collectors.toList());
    }
    
    // Updated payment check to verify course access
    public boolean isCoursePaid(String courseName, String level, String email) {
        return paymentRepo.existsByCourseNameAndStatusAndEmail(
            courseName, 
            "success", 
            email
        );
    }

	
    public BigDecimal getCoursePrice(String courseName, String level) {
//        Pageable pageable = PageRequest.of(0, 1); // Limit to 1 result
        List<BigDecimal> prices = tutorialVideoRepository.findStandardCoursePriceByCourseAndLevel(courseName, level);

        if (prices.isEmpty()) {
            throw new IllegalArgumentException(
                String.format("Price not found for course: %s, level: %s", courseName, level)
            );
        }
        
        return prices.get(0).setScale(2, RoundingMode.HALF_UP);
    }
    
    
//    
//    // Original methods kept for compatibility
//    public boolean getFileIfPaid(String fileName) {
//        Optional<PaystackPayment> fileInPaymentObj = paymentRepo.findByFileName(fileName);
//        return fileInPaymentObj.isPresent();
//    }
//    
//    public double calculateTotalCoursePrice(List<TutorialVideo> videos) {
//        return videos.stream()
//            .mapToDouble(TutorialVideo::getAmount)
//            .sum();
//    }
//
//    public double calculateRemainingPrice(List<TutorialVideo> videos) {
//        List<String> purchasedVideos = paymentRepo.findAll().stream()
//            .map(PaystackPayment::getFileName)
//            .collect(Collectors.toList());
//
//        return videos.stream()
//            .filter(video -> !purchasedVideos.contains(video.getFileName()))
//            .mapToDouble(TutorialVideo::getAmount)
//            .sum();
//    }
}