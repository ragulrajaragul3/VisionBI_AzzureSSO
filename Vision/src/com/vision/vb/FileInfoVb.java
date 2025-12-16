package com.vision.vb;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;


public class FileInfoVb {
	private String name = "";
	private String size = "";
	private String description = "";
	private List<FileInfoVb> children;
	private String date= "";
	private String groupBy= "D";
	private int downloadType = 1;
	private MultipartFile file;

    public MultipartFile getFile() {
        return file;
    }

    public void setFile(MultipartFile file) {
        this.file = file;
    }	
	public int getDownloadType() {
		return downloadType;
	}

	public void setDownloadType(int downloadType) {
		this.downloadType = downloadType;
	}

	public String getGroupBy() {
		return groupBy;
	}

	public void setGroupBy(String groupBy) {
		this.groupBy = groupBy;
	}

	private byte data[];
	public FileInfoVb(){
		
	}
	
	public FileInfoVb(String name, String size, String description) {
		this.name = name;
		this.size = size;
		this.description = description;
	}
	
	public FileInfoVb(String name, String size, byte data[], String description, List<FileInfoVb> children) {
		this.name = name;
		this.size = size;
		this.data = data;
		this.description = description;
		this.children = children;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getSize() {
		return size;
	}
	public void setSize(String size) {
		this.size = size;
	}
	public byte[] getData() {
		return data;
	}
	public void setData(byte[] data) {
		this.data = data;
	}

	public List<FileInfoVb> getChildren() {
		return children;
	}

	public void setChildren(List<FileInfoVb> children) {
		this.children = children;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public String getDate() {
		return date;
	}

	public void setDate(String date) {
		this.date = date;
	}

}