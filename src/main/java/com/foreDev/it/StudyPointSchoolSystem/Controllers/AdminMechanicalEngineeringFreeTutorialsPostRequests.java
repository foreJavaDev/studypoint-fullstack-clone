package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.foreDev.it.StudyPointSchoolSystem.Services.FileStorageServiceFreeTutorials;

import jakarta.servlet.http.HttpServletResponse;


@RestController
@RequestMapping("/uploadTutorial/Mechanical/free")
public class AdminMechanicalEngineeringFreeTutorialsPostRequests {
	
	@Autowired
	FileStorageServiceFreeTutorials fileStorageService;
	
	
	/* These are the methods for N2 Boiler maker trade */
	
	
	@PostMapping("/N2/Boiler-Maker-Trade-Theory")
    public void handleMecBMTheory2(@RequestParam MultipartFile file, double amount, Model model, HttpServletResponse httpServlet) {
		System.out.println("the method has benn called");
        try {
        	System.out.println("step  1 ");
        	fileStorageService.handleMecBMTheory2(file, amount, "BoilerMakerTradeTheory", "mechanicalN2");
        	System.out.println("sstep 2");
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            System.out.println("step   3");
            httpServlet.sendRedirect("/admin");
            System.out.println("admin page called ");
        } catch (Exception e) {
        	System.out.println("try catch not successful request");
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
}
