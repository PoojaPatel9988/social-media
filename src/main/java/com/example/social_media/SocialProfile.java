package com.example.social_media;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class SocialProfile {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int profileId;
	private String profileDescription;
	
//OneToOne relation in user to profile	(profile owner class hai)
	@OneToOne(mappedBy = "socialProfile")
	private SocialUser socialUser;
}
