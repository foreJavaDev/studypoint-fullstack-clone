package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import java.io.File;
import java.io.FileInputStream;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import org.springframework.core.io.FileSystemResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import com.foreDev.it.StudyPointSchoolSystem.DTOs.ShareStoryDTO;
import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialFreeVideo;
import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;
import com.foreDev.it.StudyPointSchoolSystem.Pojos.ShareStoryForm;
import com.foreDev.it.StudyPointSchoolSystem.Services.CourseTutorials;
import com.foreDev.it.StudyPointSchoolSystem.Services.FreeCourseTutorials;
import com.foreDev.it.StudyPointSchoolSystem.Services.JwtServiceCourses;
import com.foreDev.it.StudyPointSchoolSystem.Services.PaystackPaymentService;
import com.foreDev.it.StudyPointSchoolSystem.Services.StudentShareStory;

import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

@Controller
@RequestMapping("/student")
public class StudentGetRequests {

    private final PaystackPaymentService paystackPaymentService;
    private final FreeCourseTutorials freeCourseTutorials;
    private final CourseTutorials courseTutorials;
    private final JwtServiceCourses jwtService;
    private final StudentShareStory studentShareStory;

    public StudentGetRequests(
            CourseTutorials courseTutorials, FreeCourseTutorials freeCourseTutorials,
            PaystackPaymentService paystackPaymentService, StudentShareStory studentShareStory,
            JwtServiceCourses jwtService) {
        this.courseTutorials = courseTutorials;
        this.freeCourseTutorials = freeCourseTutorials;
        this.paystackPaymentService = paystackPaymentService;
        this.studentShareStory = studentShareStory;
        this.jwtService = jwtService;
        }

    @GetMapping("/home")
    public String handleStudentDashboard(Model model) {
        List<TutorialFreeVideo> videos = freeCourseTutorials.fetchVideosFromDatabase();
        List<PaystackPayment> studPayments = paystackPaymentService.getAllStudPayments();
        model.addAttribute("videos", videos);
        model.addAttribute("myPayments", studPayments);
        model.addAttribute("userShareStory", new ShareStoryDTO());
        return "StudentPage";
    }

    @PostMapping("/shareYourStory")
    public void shareStudentStory(
            @ModelAttribute ShareStoryForm form,
            HttpServletResponse response) throws IOException {
        ResponseEntity<String> result = studentShareStory.shareStudentStory(form);
        if (result.getStatusCode() == HttpStatus.FORBIDDEN) {
            response.sendError(404, "Story not shared");
        } else {
            response.sendRedirect("/student/home");
        }
    }

    @GetMapping("/BoilerMakerTrade/tutorials")
    public String getFullCourseDetails(
            @RequestParam String course,
            @RequestParam String level,
            @CookieValue(value = "accessToken", required = false) String token,
            Model model,
            RedirectAttributes redirectAttributes) {

        if (!isValidToken(token, course, level)) {
            redirectAttributes.addFlashAttribute("message", "Please complete payment to access this course");
            return createPaymentRedirectUrl(course, level);
        }
        
        
        List<TutorialVideo> videos = courseTutorials.fetchVideosByCourseAndFolder(course, level);
        model.addAttribute("videos", videos);
        model.addAttribute("courseName", course);
        model.addAttribute("level", level);
        model.addAttribute("coursePrice", courseTutorials.getCoursePrice(course, level));

        return "BoilerMakerTradeN2";
    }

    private boolean isValidToken(String token, String expectedCourse, String expectedLevel) {
        if (token == null || !jwtService.isTokenValid(token)) {
            return false;
        }
        return expectedCourse.equals(jwtService.extractCourseName(token)) &&
                expectedLevel.equals(jwtService.extractCourseFolder(token));
    }

    private String createPaymentRedirectUrl(String course, String level) {
        return "redirect:/student/payment-required?course=" +
                URLEncoder.encode(course, StandardCharsets.UTF_8) +
                "&level=" +
                URLEncoder.encode(level, StandardCharsets.UTF_8);
    }

    @GetMapping("/payment-required")
    public String paymentRequired(
            @RequestParam String course,
            @RequestParam String level,
            Model model) {

        try {
            model.addAttribute("courseName", course);
            model.addAttribute("level", level);
            model.addAttribute("coursePrice", courseTutorials.getCoursePrice(course, level));
            return "paymentPage";
        } catch (IllegalArgumentException e) {
            model.addAttribute("error", "Course information not available");
            return "Error";
        }
    }
    
//    @GetMapping("/video/stream/{fileName}")
//    public ResponseEntity<Resource> streamVideo(@PathVariable String fileName) {
//        System.out.println("The controller got hit for file: " + fileName);
//
//        try {
//            File videoFile = freeCourseTutorials.getVideoFile(fileName);
//            System.out.println("Resolved video file path: " + videoFile.getAbsolutePath());
//
//            if (!videoFile.exists()) {
//                System.out.println("Video not found: " + fileName);
//                return ResponseEntity.notFound().build();
//            }
//
//            FileInputStream inputStream = new FileInputStream(videoFile);
//            InputStreamResource resource = new InputStreamResource(inputStream);
//
//            HttpHeaders headers = new HttpHeaders();
//            headers.add(HttpHeaders.CONTENT_DISPOSITION, "inline;filename=" + fileName);
//            headers.add(HttpHeaders.CONTENT_TYPE, "video/mp4");
//            headers.setContentLength(videoFile.length());
//
//            return ResponseEntity.ok()
//                    .headers(headers)
//                    .body(resource);
//
//        } catch (Exception e) {
//            System.out.println("Error streaming video: " + e.getMessage());
//            e.printStackTrace();
//            return ResponseEntity.internalServerError().build();
//        }
//    }
    
    
    @GetMapping("/video/stream/{fileName}")
    public ResponseEntity<Resource> streamVideo(@PathVariable String fileName) {
        try {
            Path videoPath = Paths.get(freeCourseTutorials.getStorageDirectory(), fileName);
            Resource resource = new UrlResource(videoPath.toUri());
            if (!resource.exists()) {
                throw new RuntimeException("File not found: " + fileName);
            }

            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("video/mp4"))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found", e);
        }
    }

    
    
    @GetMapping("/stream/paid/video")
    public ResponseEntity<?> streamPaidVideo(
        @RequestParam String fileName,
        @RequestParam String courseName,
        @RequestParam String level) {
        
        System.out.println("=== STREAM VIDEO DEBUG ===");
        System.out.println("Raw Parameters:");
        System.out.println("  fileName: '" + fileName + "'");
        System.out.println("  courseName: '" + courseName + "'");
        System.out.println("  level: '" + level + "'");
        System.out.println();
        
        try {
            // Get the storage directory path
            String storageDirectory = courseTutorials.getStorageDirectory(courseName, level);
            System.out.println("Storage Directory: '" + storageDirectory + "'");
            
            // Construct full file path
            Path videoPath = Path.of(storageDirectory, fileName);
            System.out.println("Full Video Path: '" + videoPath.toString() + "'");
            
            // Check if directory exists
            File dir = new File(storageDirectory);
            System.out.println("Directory exists: " + dir.exists());
            System.out.println("Directory is directory: " + dir.isDirectory());
            
            if (dir.exists() && dir.isDirectory()) {
                System.out.println("Directory contents:");
                File[] files = dir.listFiles();
                if (files != null) {
                    for (File file : files) {
                        System.out.println("  - " + file.getName() + " (isFile: " + file.isFile() + ")");
                    }
                } else {
                    System.out.println("  Directory is empty or cannot be read");
                }
            }
            
            // Try to create resource
            Resource resource = new UrlResource(videoPath.toUri());
            System.out.println("Resource created: " + resource.getFilename());
            System.out.println("Resource exists: " + resource.exists());
            System.out.println("Resource is readable: " + resource.isReadable());
            
            if (!resource.exists()) {
                System.out.println("ERROR: Resource does not exist!");
                System.out.println("Expected path: " + videoPath.toString());
                
                // Try alternative file name matching
                if (dir.exists()) {
                    System.out.println("Searching for similar files...");
                    File[] similarFiles = dir.listFiles((d, name) -> 
                        name.toLowerCase().contains(fileName.toLowerCase().substring(0, Math.min(10, fileName.length())))
                    );
                    if (similarFiles != null && similarFiles.length > 0) {
                        System.out.println("Similar files found:");
                        for (File f : similarFiles) {
                            System.out.println("  - " + f.getName());
                        }
                    }
                }
                
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, 
                    "Video not found at path: " + videoPath.toString());
            }

            System.out.println("SUCCESS: File found, streaming...");
            
            return ResponseEntity.ok()
                    .contentType(MediaType.parseMediaType("video/mp4"))
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
                    .body(resource);
                    
        } catch (Exception e) {
            System.out.println("EXCEPTION occurred:");
            System.out.println("  Exception type: " + e.getClass().getSimpleName());
            System.out.println("  Exception message: " + e.getMessage());
            e.printStackTrace();
            
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, 
                "Error streaming video: " + e.getMessage(), e);
        }
    }
//    @GetMapping("/stream/paid/video")
//    public ResponseEntity<?> streamPaidVideo(
//        @RequestParam String fileName,
//        @RequestParam String courseName,
//        @RequestParam String level) {
//        
//    	System.out.println("the url has been reached with metadata="+fileName+"courseName="+courseName+"foulderPath="+level);
//        try {
//            Path videoPath = Path.of(courseTutorials.getStorageDirectory(courseName, level), fileName);
//            Resource resource = new UrlResource(videoPath.toUri());
//            
//        	System.out.println("try statement has been reached with metadata="+fileName+"courseName="+courseName+"foulderPath="+level);
//
//            
//            if (!resource.exists()) {
//            	System.out.println("if statement has been reached with metadata="+fileName+"courseName="+courseName+"foulderPath="+level);
//
//                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found");
//            }
//
//            return ResponseEntity.ok()
//                    .contentType(MediaType.parseMediaType("video/mp4"))
//                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
//                    .body(resource);
//        } catch (Exception e) {
//            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error streaming video", e);
//        }
//    }
    
//    @GetMapping("/stream/paid/video/{fileName}")
//    public ResponseEntity<?> streamPaidVideo(
//        @PathVariable String fileName,
//        @RequestParam String courseName,
//        @RequestParam String level) {
//        
//        try {
//            // Decode the filename first
//            String decodedFileName = URLDecoder.decode(fileName, StandardCharsets.UTF_8.name());
//            
//            // Get the storage directory
//            String storageDir = courseTutorials.getStorageDirectory(courseName, level);
//            Path videoPath = Path.of(storageDir, decodedFileName);
//            
//            Resource resource = new UrlResource(videoPath.toUri());
//            
//            if (!resource.exists()) {
//                return ResponseEntity.notFound().build();
//            }
//
//            // Determine content type dynamically
//            String contentType = Files.probeContentType(videoPath);
//            if (contentType == null) {
//                contentType = "video/mp4"; // default if probe fails
//            }
//
//            return ResponseEntity.ok()
//                    .contentType(MediaType.parseMediaType(contentType))
//                    .header(HttpHeaders.CONTENT_DISPOSITION, 
//                           "inline; filename=\"" + resource.getFilename() + "\"")
//                    .body(resource);
//        } catch (Exception e) {
//            e.printStackTrace(); // Log the error for debugging
//            return ResponseEntity.internalServerError()
//                   .body("Error streaming video: " + e.getMessage());
//        }
//    }
//    
    
    
    
    
}



