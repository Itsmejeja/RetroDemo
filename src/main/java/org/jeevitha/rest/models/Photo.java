package org.jeevitha.rest.models;

import com.google.gson.annotations.SerializedName;

public class Photo{

	@SerializedName("author")
	private String author;

	@SerializedName("width")
	private int width;

	@SerializedName("download_url")
	private String downloadUrl;

	@SerializedName("id")
	private String id;

	@SerializedName("url")
	private String url;

	@SerializedName("height")
	private int height;

	public String getAuthor(){
		return author;
	}

	public int getWidth(){
		return width;
	}

	public String getDownloadUrl(){
		return downloadUrl;
	}

	public String getId(){
		return id;
	}

	public String getUrl(){
		return url;
	}

	public int getHeight(){
		return height;
	}
}