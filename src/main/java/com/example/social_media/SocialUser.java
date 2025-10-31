package com.example.social_media;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Entity
@Data
public class SocialUser{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int userId;
	private String userName;
	
//OneToOne relation user to profile	
	@OneToOne
	@JoinColumn(name = "SProfile_ID")
	private SocialProfile socialProfile;
	
	@OneToMany(mappedBy = "socialUser")
	private List<SocialPost> socialPost;
	
	@ManyToMany(mappedBy = "users")
	private List<SocialGroup> groups;
}
