package com.foreDev.it.StudyPointSchoolSystem.Controllers;

import com.foreDev.it.StudyPointSchoolSystem.Models.PaystackPayment;
import com.foreDev.it.StudyPointSchoolSystem.Models.TutorialVideo;
import com.foreDev.it.StudyPointSchoolSystem.Repositories.TutorialVideoRepository;
import com.foreDev.it.StudyPointSchoolSystem.Services.PaystackPaymentService;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.List;

@Controller
public class PaystackGetRequests {

    private final PaystackPaymentService paystackPaymentService;
    private final TutorialVideoRepository tutorialVideoRepository;

    public PaystackGetRequests(PaystackPaymentService paystackPaymentService,
                               TutorialVideoRepository tutorialVideoRepository) {
        this.paystackPaymentService = paystackPaymentService;
        this.tutorialVideoRepository = tutorialVideoRepository;
    }
    
    @GetMapping({"/verify-payment/{paymentReference}", "/verify-payment"})
    public String verifyPayment(
            @PathVariable(required = false) String paymentReference,
            @RequestParam(required = false) String reference,
            HttpServletResponse response,
            Model model) throws UnsupportedEncodingException {

        // Use whichever reference was passed
        String finalReference = paymentReference != null ? paymentReference : reference;

        System.out.println("⚙️ Verifying payment for reference: " + finalReference);

        try {
            PaystackPayment payment = paystackPaymentService.verifyTransaction(finalReference);

            if ("success".equals(payment.getStatus())) {
                System.out.println("✅ Payment verified. Setting JWT cookie...");

                Cookie cookie = new Cookie("accessToken", payment.getJwtToken());
                cookie.setHttpOnly(true);
                cookie.setSecure(true); // Enable HTTPS in production
                cookie.setPath("/");
                cookie.setMaxAge(30 * 24 * 60 * 60); // 30 days
                response.addCookie(cookie);

                String course = payment.getCourseName();
                String level = payment.getCourseFolderPath();

                model.addAttribute("courseName", course);
                model.addAttribute("level", level);

                List<TutorialVideo> videos = tutorialVideoRepository.findByCourseNameAndLocation(course, level);
                model.addAttribute("videos", videos);

                return "redirect:/student/BoilerMakerTrade/tutorials?course=" +
                        URLEncoder.encode(course, "UTF-8") +
                        "&level=" + URLEncoder.encode(level, "UTF-8");
            } else {
                return "redirect:/payment-failed?reference=" + URLEncoder.encode(finalReference, "UTF-8");
            }
        } catch (Exception e) {
            System.out.println("🚨 Error verifying payment: " + e.getMessage());
            return "redirect:/payment-error?message=" + URLEncoder.encode("Payment verification failed", "UTF-8");
        }
    }

}