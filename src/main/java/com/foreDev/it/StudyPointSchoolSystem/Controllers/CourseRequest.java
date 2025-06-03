/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import org.springframework.stereotype.Controller;

@Controller
public class CourseRequest {

//    private final CourseTutorials courseTutorials;
//    private final JwtServiceCourses jwtService;
//
//    public CourseRequest(CourseTutorials courseTutorials, JwtServiceCourses jwtService) {
//        this.courseTutorials = courseTutorials;
//        this.jwtService = jwtService;
//    }
//
//    @GetMapping("/BoilerMakerTrade/tutorials")
//    public String getFullCourseDetails(
//            @RequestParam String course,
//            @RequestParam String level,
//            @CookieValue(value = "accessToken", required = false) String token,
//            Model model,
//            RedirectAttributes redirectAttributes) {
//        
//        // Validate token exists and is valid
//        if (!isValidToken(token, course, level)) {
//            redirectAttributes.addFlashAttribute("message", "Please complete payment to access this course");
//            return createPaymentRedirectUrl(course, level);
//        }
//        
//        // Fetch videos for this course
//        List<TutorialVideo> videos = courseTutorials.fetchVideosByCourseAndFolder(course, level);
//        model.addAttribute("videos", videos);
//        model.addAttribute("courseName", course);
//        model.addAttribute("level", level);
//
//        return "BoilerMakerTradeN2";
//    }
//
//    @GetMapping("/video/stream/{fileName}")
//    public ResponseEntity<?> streamVideo(
//            @PathVariable String fileName,
//            @CookieValue(value = "accessToken", required = false) String token,
//            RedirectAttributes redirectAttributes) {
//        
//        // Validate token exists
//        if (token == null || !jwtService.isTokenValid(token)) {
//            redirectAttributes.addFlashAttribute("message", "Please complete payment to access this video");
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(URI.create(createPaymentRedirectUrl(fileName)))
//                    .build();
//        }
//        
//        // Get course info from token
//        String courseName = jwtService.extractCourseName(token);
//        String courseFolder = jwtService.extractCourseFolder(token);
//        
//        // Additional security check
//        if (!courseTutorials.isVideoInCourseFolder(fileName, courseFolder)) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Access denied to this video");
//        }
//
//        return streamVideoFile(courseName, courseFolder, fileName);
//    }
//
//    // Helper methods
//    private boolean isValidToken(String token, String expectedCourse, String expectedLevel) {
//        if (token == null || !jwtService.isTokenValid(token)) {
//            return false;
//        }
//        return expectedCourse.equals(jwtService.extractCourseName(token)) && 
//               expectedLevel.equals(jwtService.extractCourseFolder(token));
//    }
//
//    private String createPaymentRedirectUrl(String course, String level) {
//        return "/payment-required?course=" + URLEncoder.encode(course, StandardCharsets.UTF_8) 
//               + "&level=" + URLEncoder.encode(level, StandardCharsets.UTF_8);
//    }
//
//    private String createPaymentRedirectUrl(String fileName) {
//        return "/payment-required?fileName=" + URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//    }
//
//    private ResponseEntity<?> streamVideoFile(String courseName, String folderPath, String fileName) {
//        try {
//            Path videoPath = Path.of(courseTutorials.getStorageDirectory(courseName, folderPath), fileName);
//            Resource resource = new UrlResource(videoPath.toUri());
//            
//            if (!resource.exists()) {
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
//
//    @GetMapping("/payment-required")
//    public String paymentRequired(
//            @RequestParam String course,
//            @RequestParam String level,
//            Model model) {
//        
//        try {
//            model.addAttribute("courseName", course);
//            model.addAttribute("level", level);
////            model.addAttribute("coursePrice", courseTutorials.getCoursePrice(course, level));
//            return "paymentPage";
//        } catch (IllegalArgumentException e) {
//            model.addAttribute("error", "Course information not available");
//            return "paymentPage";
//        }
//    }
}


///...............................................................................................................................................


//@Controller
//public class CourseRequest {
//
//    @Autowired
//    private CourseTutorials courseTutorials;
//    
//    @Autowired
//    private JwtServiceCourses jwtService;
//
//    @GetMapping("/BoilerMakerTrade/tutorials")
//    public String getFullCourseDetails(
//            @CookieValue(value = "accessToken", required = false) String token,
//            Model model,
//            RedirectAttributes redirectAttributes) {
//        
//        // Validate token
//        if (token == null || !jwtService.isTokenValid(token)) {
//            redirectAttributes.addFlashAttribute("message", "Please complete payment to access this course");
//            return "redirect:/payment-required?course=BoilerMakerTrade";
//        }
//        
//        // Get course folder from token
//        String courseFolder = jwtService.extractCourseFolder(token);
//        
//        // Fetch videos for this course
//        List<TutorialVideo> videos = courseTutorials.fetchVideosByCourseAndFolder("BoilerMakerTrade", courseFolder);
//        model.addAttribute("videos", videos);
//
//        return "BoilerMakerTradeN2";
//    }
//
//    @GetMapping("/video/stream/{fileName}")
//    public ResponseEntity<?> streamVideo(
//            @PathVariable String fileName,
//            @CookieValue(value = "accessToken", required = false) String token,
//            RedirectAttributes redirectAttributes) {
//        
//        // Validate token
//        if (token == null || !jwtService.isTokenValid(token)) {
//            redirectAttributes.addFlashAttribute("message", "Please complete payment to access this video");
//            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(URI.create("/payment-required?fileName=" + encodedFileName))
//                    .build();
//        }
//        
//        // Verify the video belongs to the paid course
//        String courseFolder = jwtService.extractCourseFolder(token);
//        if (!courseTutorials.isVideoInCourseFolder(fileName, courseFolder)) {
//            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "You don't have access to this video");
//        }
//
//        // Stream the video
//        try {
//            // Get course name from token or video metadata
//            String courseName = jwtService.extractCourseName(token); // Add this method to JwtService
//            
//            // Use the updated getStorageDirectory with parameters
//            Path videoPath = Path.of(courseTutorials.getStorageDirectory(courseName, courseFolder), fileName);
//            Resource resource = new UrlResource(videoPath.toUri());
//            
//            if (!resource.exists()) {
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
//}







//
//
//
//@Controller
//public class CourseRequest {
//
//    @Autowired
//    private CourseTutorials courseTutorials;
//
////    @GetMapping("/BoilerMakerTrade/tutorials")
////    public String getAllVideos(Model model) {
////        // Fetch videos from the database
////        List<TutorialVideo> videos = courseTutorials.fetchVideosFromDatabase();
////        model.addAttribute("videos", videos);
////        return "BoilerMakerTradeN2"; // Thymeleaf template name
////    }
//    
//    @GetMapping("/BoilerMakerTrade/tutorials")
//    public String getFullCourseDetails(Model model) {
//        // Fetch all videos and their prices
//        List<TutorialVideo> videos = courseTutorials.fetchVideosFromDatabase();
//        
////        // Calculate the total price of the course
////        double totalCoursePrice = courseTutorials.calculateTotalCoursePrice(videos);
////
////        // Calculate the remaining price (after subtracting paid videos)
////        double remainingPrice = courseTutorials.calculateRemainingPrice(videos);
//
//        // Add details to the model
//        model.addAttribute("videos", videos);
////        model.addAttribute("totalCoursePrice", totalCoursePrice);
////        model.addAttribute("remainingPrice", remainingPrice);
//
//        return "BoilerMakerTradeN2"; // Thymeleaf template for the full course
//    }
//
//    
//    @GetMapping("/video/stream/{fileName}")
//    public ResponseEntity<?> streamVideo(
//            @PathVariable String fileName, 
//            RedirectAttributes redirectAttributes) {
//        
//        // Check if the video is paid for before streaming
//    	System.out.println("filename is " + fileName + "and payment reference = ");
//        boolean videoOptional = courseTutorials.getFileIfPaid(fileName);
//
//        if (videoOptional == false) {
//        	System.out.println("step 6");
//            // Redirect to payment page with relevant information
//            redirectAttributes.addFlashAttribute("message", "You must complete payment to access this video.");
//            redirectAttributes.addFlashAttribute("fileName", fileName);
//
//            // Encode the file name for URL safety
//            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
//
//            return ResponseEntity.status(HttpStatus.FOUND)
//                    .location(URI.create("/payment1?fileName=" + encodedFileName))
//                    .build();
//        }
//
//        // Proceed to stream the video if payment is valid
//        try {
//        	System.out.println("step 7");
//            Path videoPath = Path.of(courseTutorials.getStorageDirectory(), fileName);
//            Resource resource = new UrlResource(videoPath.toUri());
//            if (!resource.exists()) {
//            	System.out.println("step 8");
//                throw new RuntimeException("File not found: " + fileName);
//            }
//
//            return ResponseEntity.ok()
//                    .contentType(MediaType.parseMediaType("video/mp4"))
//                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
//                    .body(resource);
//        } catch (Exception e) {
//        	System.out.println("step 9");
//            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found", e);
//        }
//    }
//    
//    
////    @GetMapping("/video/stream/{fileName}")
////    public ResponseEntity<?> streamVideo(
////            @PathVariable String fileName, 
////            @RequestParam(required = false) String paymentReference,
////            RedirectAttributes redirectAttributes) {
////        
////        // Check if the video is paid for before streaming
////    	System.out.println("filename is " + fileName + "and payment reference = ");
////        Optional<TutorialVideo> videoOptional = courseTutorials.getFileIfPaid(fileName, paymentReference);
////
////        if (videoOptional.isEmpty()) {
////        	System.out.println("step 6");
////            // Redirect to payment page with relevant information
////            redirectAttributes.addFlashAttribute("message", "You must complete payment to access this video.");
////            redirectAttributes.addFlashAttribute("fileName", fileName);
////
////            // Encode the file name for URL safety
////            String encodedFileName = URLEncoder.encode(fileName, StandardCharsets.UTF_8);
////
////            return ResponseEntity.status(HttpStatus.FOUND)
////                    .location(URI.create("/payment1?fileName=" + encodedFileName))
////                    .build();
////        }
////
////        // Proceed to stream the video if payment is valid
////        try {
////        	System.out.println("step 7");
////            Path videoPath = Paths.get(courseTutorials.getStorageDirectory(), fileName);
////            Resource resource = new UrlResource(videoPath.toUri());
////            if (!resource.exists()) {
////            	System.out.println("step 8");
////                throw new RuntimeException("File not found: " + fileName);
////            }
////
////            return ResponseEntity.ok()
////                    .contentType(MediaType.parseMediaType("video/mp4"))
////                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + resource.getFilename() + "\"")
////                    .body(resource);
////        } catch (Exception e) {
////        	System.out.println("step 9");
////            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Video not found", e);
////        }
////    }
//    
//    @GetMapping("/payment")
//    public String paymentPage(@RequestParam String fileName, Model model) {
//        model.addAttribute("fileName", fileName);
//        return "paymentPage"; // Thymeleaf template for payment
//    }
//}
//
