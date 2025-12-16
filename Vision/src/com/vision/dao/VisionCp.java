package com.vision.dao;

import com.jolbox.bonecp.BoneCPDataSource;
import com.vision.util.ValidationUtil;


/*public class VisionCp extends BoneCPDataSource {
	private static final long serialVersionUID = 1L;
	public VisionCp(String password){
		  super(); 
		  password = ValidationUtil.passwordDecrypt(password);
		  System.out.println("VisionCp : "+password);
		  getConfig().setPassword(password);
	 }
	 public VisionCp() {
		System.out.println("VisionCp : Cons");
	}
}*/



public class VisionCp extends BoneCPDataSource {
	private static final long serialVersionUID = 1L;
	public VisionCp(String password){
		  super(); 
		  password = ValidationUtil.passwordDecrypt(password);
		  super.setPassword(password);
	 }
}