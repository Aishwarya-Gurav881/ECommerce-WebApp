package com.example.demo.Service;

import java.security.Principal;

import org.springframework.ui.ModelMap;
import org.springframework.validation.BindingResult;

import com.example.demo.dto.PasswordDto;
import com.example.demo.dto.UserDto;

import jakarta.servlet.http.HttpSession;

public interface UserService {
	String registerUser(UserDto userDto, BindingResult result, HttpSession session);

	String confirmOtp(Long id, int otp, HttpSession session);

	String resendOtp(Long id, HttpSession session);

	String forgotPassword(String email, HttpSession session);

	String resetPassword(PasswordDto passwordDto, BindingResult result, HttpSession session, Long id, ModelMap map);

	String addToCart(Long id, HttpSession session, Principal principal);

	String viewCart(HttpSession session, Principal principal, ModelMap map);

	String increase(HttpSession session, Long id, ModelMap map);

	String decrease(HttpSession session, Long id, ModelMap map);

	String checkout(HttpSession session, Principal principal, ModelMap map);

	String paymentSuccess(String paymentId, String orderId, String signature, String address, Principal principal,
			HttpSession session, ModelMap map);

	String viewOrders(Principal principal, HttpSession session, ModelMap map);
}