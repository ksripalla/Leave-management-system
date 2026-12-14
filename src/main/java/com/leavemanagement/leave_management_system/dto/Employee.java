package com.leavemanagement.leave_management_system.dto;

import jakarta.persistence.*;

@Entity
@Table(name = "employee")
public class Employee {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    @Column(unique = true)
	    private String email;

	    private String password;

	    @Enumerated(EnumType.STRING)
	    private Role role;

	    @ManyToOne
	    @JoinColumn(name = "manager_id")
	    private Employee manager;

	    public Long getId() { return id; }
	    public void setId(Long id) { this.id = id; }

	    public String getName() { return name; }
	    public void setName(String name) { this.name = name; }

	    public String getEmail() { return email; }
	    public void setEmail(String email) { this.email = email; }

	    public String getPassword() { return password; }
	    public void setPassword(String password) { this.password = password; }

	    public Role getRole() { return role; }
	    public void setRole(Role role) { this.role = role; }

	    public Employee getManager() { return manager; }
	    public void setManager(Employee manager) { this.manager = manager; }
	}


