package com.tka.model;

import java.util.Objects;

public class User {

	private String id;
	private String username;
	private String email;
	private String mobile;
	private String course;
	private String gender;
	private String state;

	public User(String id, String username, String email, String mobile, String course, String gender, String state) {

		this.id = id;
		this.username = username;
		this.email = email;
		this.mobile = mobile;
		this.course = course;
		this.gender = gender;
		this.state = state;
	}

	public String getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getEmail() {
		return email;
	}

	public String getMobile() {
		return mobile;
	}

	public String getCourse() {
		return course;
	}

	public String getGender() {
		return gender;
	}

	public String getState() {
		return state;
	}

	@Override
	public String toString() {
		return "User{" + "id='" + id + '\'' + ", username='" + username + '\'' + ", email='" + email + '\''
				+ ", mobile='" + mobile + '\'' + ", course='" + course + '\'' + ", gender='" + gender + '\''
				+ ", state='" + state + '\'' + '}';
	}

	@Override
	public boolean equals(Object o) {

		if (this == o)
			return true;

		if (!(o instanceof User))
			return false;

		User user = (User) o;

		return Objects.equals(id, user.id) && Objects.equals(username, user.username)
				&& Objects.equals(email, user.email) && Objects.equals(mobile, user.mobile)
				&& Objects.equals(course, user.course) && Objects.equals(gender, user.gender)
				&& Objects.equals(state, user.state);
	}

	@Override
	public int hashCode() {

		return Objects.hash(id, username, email, mobile, course, gender, state);
	}
}
