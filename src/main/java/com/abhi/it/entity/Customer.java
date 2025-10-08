package com.abhi.it.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Customer {
	@Id
	@Column(name = "`index`")
	// index Is keyword in Mysql ok
	private String index;
	private String user_Id;
	private String first_Name;
	private String last_Name;
	private String sex;
	private String email;
	private String phone;
	private String date_of_birth;
	private String job_Title;
}