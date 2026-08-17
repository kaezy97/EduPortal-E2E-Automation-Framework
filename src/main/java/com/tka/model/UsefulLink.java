package com.tka.model;

import java.util.Objects;

public class UsefulLink {

	private String sr;
	private String content;
	private String click;

	public UsefulLink(String sr, String content, String click) {
		super();
		this.sr = sr;
		this.content = content;
		this.click = click;
	}

	public String getSr() {
		return sr;
	}

	public String getContent() {
		return content;
	}

	public String getClick() {
		return click;
	}

	@Override
	public int hashCode() {
		return Objects.hash(click, content, sr);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		UsefulLink other = (UsefulLink) obj;
		return Objects.equals(click, other.click) && Objects.equals(content, other.content)
				&& Objects.equals(sr, other.sr);
	}

	@Override
	public String toString() {
		return "UsefulLink [sr=" + sr + ", content=" + content + ", click=" + click + "]";
	}
	
	

}
