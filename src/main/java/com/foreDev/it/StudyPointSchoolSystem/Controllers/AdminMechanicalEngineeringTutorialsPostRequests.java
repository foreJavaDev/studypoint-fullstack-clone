/**
 * 
 */
package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;
import com.foreDev.it.StudyPointSchoolSystem.Services.FileStorageService;
import jakarta.servlet.http.HttpServletResponse;

/**
 * 
 */

@RestController
@RequestMapping("/uploadTutorial/Mechanical/paid")
public class AdminMechanicalEngineeringTutorialsPostRequests {
	
	@Autowired
	FileStorageService fileStorageService;
	
	
	/* These are the methods for N2 Boiler maker trade */
	
	
	@PostMapping("/N2/Boiler-Maker-Trade-Theory")
    public void handleMecBMTheory2(@RequestParam MultipartFile file, double amount, Model model, HttpServletResponse httpServlet) {
		System.out.println("the method has benn called");
        try {
        	System.out.println("step  1 ");
        	fileStorageService.handleMecBMTheory2(file, amount, "BoilerMakerTradeTheory", "mechanicalN2");
        	System.out.println("sstep 2");
//            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            System.out.println("step   3");
            httpServlet.sendRedirect("/admin");
            System.out.println("admin page called ");
        } catch (Exception e) {
        	System.out.println("try catch not successful request");
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/BMT-Engineerin-Mathematics")
    public void handleMecBMTMath2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTMath2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/BMT_Engineering-Science")
    public void handleMecBMTScie2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTScie2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/BMT-Mechanical-Drawing")
    public void handleMecBMTMecDrw2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTMecDrw2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	/* These are the methods for N3 Boiler maker trade */
	
	
	@PostMapping("/N3/Boiler-Maker-Trade-Theory")
    public void handleMecBMTheory3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTheory3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/BMT-Engineering-Mathematics")
    public void handleMecBMTMath3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTMath3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/BMT-Engineering-Science")
    public void handleMecBMTScie3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTScie3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/BMT-Boiler-Maker-Trade-Theory")
    public void handleMecBMTMecDrw3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecBMTMecDrw3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
	/*  Below are the method for N2 diesel trade */
	
	
	@PostMapping("/N2/Diesel-Trade-Theory")
    public void handleMecDTTheory2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTTheory2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/DT-Engineering-Mathematics")
    public void handleMecDTMath2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTMath2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/DT-Engineering-Science")
    public void handleMecDTScie2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTScie2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/DT-Boiler-Maker-Trade-Theory")
    public void handleMecDTDrw2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTDrw2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	/* These are the methods for N3 Diesel trade */
	
	
	@PostMapping("/N3/Diesel-Trade-Theory")
    public void handleMecDTTheory3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTTheory3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/DT-Engineering-Mathematics")
    public void handleMecDTMath3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTMath3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/DT-Engineering-Science")
    public void handleMecDTScie3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTScie3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/DT-Boiler-Maker-Trade-Theory")
    public void handleMecDTMecDrw3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecDTMecDrw3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	/* These are the methods for fitting and machining */
	
	
	@PostMapping("/N2/fitting-machining")
    public void handleMecFM2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFM2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/FM-Engineering-Mathematics")
    public void handleMecFMMath2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMMath2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/FM-Engineering-Science")
    public void handleMecFMScie2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMScie2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N2/FM-Engineering-Drawing")
    public void handleMecFMDrw2(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMDrw2(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
/* These are the methods for N3 fitting and machining */
	
	
	@PostMapping("/N3/mechano-technology")
    public void handleMecFM3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFM3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/FM-Engineering-Mathematics")
    public void handleMecFMMath3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMMath3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/FM-Engineering-physics")
    public void handleMecFMScie3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMScie3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N3/FM-Engineering-Drawing")
    public void handleMecFMDrw3(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecFMDrw3(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
	
	
	/* These are the methods under N4 mechanical engineering*/
	
	
	
	@PostMapping("/N4/ME-Engineering-Mathematics")
    public void handleMecMEMath4(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEMath4(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N4/ME-Engineering-Science")
    public void handleMecMEScie4(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEScie4(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N4/ME-Engineering-Drawing")
    public void handleMecMEDrw4(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEDrw4(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
	
/* These are the methods under N5 mechanical engineering*/
	
	
	
	@PostMapping("/N5/ME-Engineering-Mathematics")
    public void handleMecMEMath5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEMath5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-Engineering-physics")
    public void handleMecMEEPhysics5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEEPhysics5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-Mechanical-Drawing-Design")
    public void handleMecMEDrw5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEDrw5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-Fluid-Mechanincs")
    public void handleMecMEFMec5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEFMec5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-Mechano-techniques")
    public void handleMecMEMTec5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEMTec5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-power-machines")
    public void handleMecMEPMachines(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEPMachines5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-strength")
    public void handleMecMEStrength5(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEStrength5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N5/ME-computer-aided-drafting")
    public void handleMecCEDrafting(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecCEDrafting5(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
	
/* These are the methods under N6 mechanical engineering*/
	
	@PostMapping("/N6/ME-Engineering-Mathematics")
    public void handleMecMEMath6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEMath6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-Engineering-physics")
    public void handleMecMEEPhysics6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEEPhysics6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-Mechanical-Drawing-Design")
    public void handleMecMEDrw6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEDrw6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-Fluid-Mechanincs")
    public void handleMecMEFMec6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEFMec6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-Mechano-techniques")
    public void handleMecMEMTec6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEMTec6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-power-machines")
    public void handleMecMEPMachine6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEPMachine6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-strength")
    public void handleMecMEStrength6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecMEStrength6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	@PostMapping("/N6/ME-computer-aided-drafting")
    public void handleMecCEDrafting6(@RequestParam MultipartFile file, Model model, HttpServletResponse httpServlet) {
        try {
            fileStorageService.handleMecCEDrafting6(file);
            model.addAttribute("message", "File uploaded successfully: " + file.getOriginalFilename());
            httpServlet.sendRedirect("/admin");
        } catch (Exception e) {
            model.addAttribute("message", "Failed to upload file: " + e.getMessage());
        }
    }
	
	
	
}