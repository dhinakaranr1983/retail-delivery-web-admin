package com.web.admin.controller.security;

import java.util.Optional;
import java.sql.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.web.admin.dto.common.OtpRequest;
import com.web.admin.dto.common.OtpResponse;
import com.web.admin.dto.common.RefreshTokenRequest;
import com.web.admin.dto.common.RequestDTO;
import com.web.admin.dto.common.TokenWithUserDTO;
import com.web.admin.dto.common.UserDTO;
import com.web.admin.entity.User;
import com.web.admin.service.IJwtService;
import com.web.admin.service.IOtpService;
import com.web.admin.service.IUserService;
import com.web.admin.util.MapperUtils;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthenticationController {

	@Autowired
	private IOtpService otpService;

	@Autowired
	private IJwtService jwtService;

	@Autowired
	private IUserService userService;

	@PostMapping("/generate-otp")
	public ResponseEntity<OtpResponse> generateOtp(@Valid @RequestBody OtpRequest request) {
		try {
			String otp = otpService.generateOtp(request.getPhoneNumber());
			boolean isUser = userService.isUserExistsByPhoneAndType(request.getPhoneNumber(), request.getUserType());
			return ResponseEntity.ok(new OtpResponse("OTP generated successfully : " + otp, true, null, null, isUser));
		} catch (Exception e) {
			return ResponseEntity.badRequest()
					.body(new OtpResponse("Failed to generate OTP: " + e.getMessage(), false, null, null, false));
		}
	}

	@PostMapping("/refresh-token")
	public ResponseEntity<OtpResponse> refreshToken(@Valid @RequestBody RefreshTokenRequest request) {
		try {
			// Validate the refresh token
			String phoneNumber = jwtService.validateRefreshToken(request.getRefreshToken());
			String userTypeFromToken = jwtService.extractUserType(request.getRefreshToken());

			if (phoneNumber != null && userTypeFromToken != null) {
				// Generate new JWT tokens using userType from refresh token
				Optional<User> userOptional = userService.getUserByPhoneAndType(phoneNumber, userTypeFromToken);
				String newAccessToken = jwtService.generateAccessToken(phoneNumber, userTypeFromToken);
				String newRefreshToken = jwtService.generateRefreshToken(phoneNumber, userTypeFromToken);
				boolean isUser = userOptional.isPresent();
				return ResponseEntity.ok(
						new OtpResponse("Token refreshed successfully", true, newAccessToken, newRefreshToken, isUser));
			} else {
				return ResponseEntity.badRequest()
						.body(new OtpResponse("Invalid refresh token", false, null, null, false));
			}
		} catch (Exception e) {
			return ResponseEntity.badRequest()
					.body(new OtpResponse("Failed to refresh token: " + e.getMessage(), false, null, null, false));
		}
	}

	@PostMapping("/login")
	public ResponseEntity<?> login(@Valid @RequestBody RequestDTO request) {
		boolean isValid = otpService.validateOtp(request.getNbPhone(), request.getOtp());
		if (!isValid) {
			return ResponseEntity.badRequest().body("Invalid OTP or phone number");
		}

		String token = jwtService.generateAccessToken(request.getNbPhone(), request.getUserType());
		String refreshToken = jwtService.generateRefreshToken(request.getNbPhone(), request.getUserType());
		Timestamp tokenExpiry = new Timestamp(jwtService.getTokenExpiry(token));

		Optional<User> userOptional = userService.getUserByPhoneAndType(request.getNbPhone(), request.getUserType());
		if (userOptional.isEmpty()) {
			TokenWithUserDTO response = new TokenWithUserDTO(null, token, refreshToken, tokenExpiry, null);
			return ResponseEntity.ok(response);
		}

		UserDTO userDTO = MapperUtils.toUserDTO(userOptional.get());
		TokenWithUserDTO response = new TokenWithUserDTO(userDTO, token, refreshToken, tokenExpiry, userDTO.getIdUser());
		return ResponseEntity.ok(response);
	}

	@GetMapping("/public/status")
	public String status() {
		return "Authentication service is running!";
	}
}
