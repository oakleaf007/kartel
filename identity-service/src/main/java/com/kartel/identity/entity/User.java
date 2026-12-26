package com.kartel.identity.entity;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;


@Entity
@Table(name="users", schema="identity")
public class User {
	
	@Id
	@GeneratedValue(strategy= GenerationType.UUID)
	private UUID id;
	
// username no need to be unique as we authenticate with only email
	@Column(nullable=false, unique= false, length = 50)
	private String username;
	
	@Column(nullable=false, unique=true)
	private String email;
	
	@Column(nullable=false)
	private String hashedPassword;
	
	@ManyToMany(fetch= FetchType.EAGER)
	@JoinTable(
			name= "user_roles",
			schema= "identity",
			joinColumns= @JoinColumn(name= "user_id"),
			inverseJoinColumns= @JoinColumn(name= "role_id")
			)
	private Set<Role> roles = new HashSet<>();
	
	@Column(nullable=false)
	private boolean isEnabled=true;
	
	  @Column(nullable = false, updatable = false)
	private Instant createdAt;
	
	private Instant updatedAt;

	@PrePersist
	protected void onCreate() {
		createdAt= Instant.now();
		updatedAt= createdAt;
	}
	
	@PreUpdate
	protected void onUpdate() {
		updatedAt = Instant.now();
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getHashedPassword() {
		return hashedPassword;
	}

	public void setHashedPassword(String hashedPassword) {
		this.hashedPassword = hashedPassword;
	}

	public Set<Role> getRoles() {
		return roles;
	}

	public void setRoles(Set<Role> roles) {
		this.roles = roles;
	}
	
	public void addRole(Role role) {
this.roles.add(role);
	}

	public boolean isEnabled() {
		return isEnabled;
	}

	public void setEnabled(boolean isEnabled) {
		this.isEnabled = isEnabled;
	}

	public Instant getCreatedAt() {
		return createdAt;
	}

	public void setCreatedAt(Instant createdAt) {
		this.createdAt = createdAt;
	}

	public Instant getUpdatedAt() {
		return updatedAt;
	}

	public void setUpdatedAt(Instant updatedAt) {
		this.updatedAt = updatedAt;
	}
	
	
	
	
}
