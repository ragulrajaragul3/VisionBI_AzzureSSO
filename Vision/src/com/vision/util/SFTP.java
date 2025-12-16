package com.vision.util;

import java.util.ArrayList;
import java.util.List;
import java.util.Vector;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.parser.UnixFTPEntryParser;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.UserInfo;

public class SFTP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SFTP sftpCall = new SFTP();
		sftpCall.listFilesFromSFtpServer(1, "");
	}
	public void listFilesFromSFtpServer(int dirType,String orderBy){
        try{
        	int DIR_TYPE_DOWNLOAD = 1;
        	JSch jsch = new JSch();  
        	String getServerType = "UNIX";
        	String getTimezoneId = "Africa/Nairobi";
			jsch.setKnownHosts("D:\\Vision_HOME\\");
//			System.out.println("KnownHostsFileName :: : "+getKnownHostsFileName());
//			System.out.println("UserName : "+getUserName()+" HostName : "+getHostName());
			Session session = jsch.getSession( "c827265", "10.235.5.126" ); 
			{   // "interactive" version   // can selectively update specified known_hosts file    
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				//  examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();   
				session.setUserInfo(ui);    // OR non-interactive version. Relies in host key being in known-hosts file   
				session.setPassword("Sunoida@123456");
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel( "sftp" ); 
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			System.out.println("Connection Successfull......................");
			String downloadDir = "";
			String buildLogsDir = "";
			System.out.println("PWD : "+sftpChannel.pwd());
//			System.out.println("downloadDir : "+downloadDir+" buildLogsDir : "+buildLogsDir+" DIR_TYPE_DOWNLOAD : "+DIR_TYPE_DOWNLOAD);
			if(dirType == DIR_TYPE_DOWNLOAD){
				sftpChannel.cd(downloadDir);
			}else{
				sftpChannel.cd(buildLogsDir);
			}
//			System.out.println("After PWD : "+sftpChannel.pwd());
//			System.out.println("Changed Dir...");
			Vector<LsEntry> vtc=  sftpChannel.ls("*.*");
			sftpChannel.disconnect();
			session.disconnect();
//			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			System.out.println("getServerType() : "+getServerType+" getTimezoneId() : "+getTimezoneId);
			FTPClientConfig conf1 = new FTPClientConfig(getServerType);
			conf1.setServerTimeZoneId(getTimezoneId);
			UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf1);
			
			List<FTPFile> lfiles = new ArrayList<FTPFile>(vtc.size());
			System.out.println(" vtc.size() : "+vtc.size());
			System.out.println("----TEST---------------");
			for(LsEntry lsEntry :  vtc) {
				System.out.println("lsEntry.getLongname() : "+lsEntry.getLongname());
				FTPFile file= unixFtpEntryParser.parseFTPEntry(lsEntry.getLongname());
				System.out.println("file : "+file);
				if(file != null)
					lfiles.add(file);
			}
			System.out.println("-------------------");
			System.out.println("Lfiles Size : "+lfiles.size());
			/*for(FTPFile fileName:lfiles){
				if(fileName.getName().endsWith(".zip") || fileName.getName().endsWith(".tar")) continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName.getName());
				fileInfoVb.setSize(formatFileSize(fileName.getSize()));
				if(dirType == 1){
					fileInfoVb.setDate(formatDate(fileName));
					lFileList.add(fileInfoVb);
				}
				if(dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"_")>0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if(dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON") && StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")<=0)){
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH)+1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0", 2)+"-"+year);
					lFileList.add(fileInfoVb);
				}else if((dirType == 2 || dirType == 1)&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")>0)){
					//fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}*/
        }
        catch (Exception e) {
			e.printStackTrace();
		}
	}
	public class MyUserInfo implements UserInfo{
	    public String getPassword(){ return "Sunoida@123456"; }
	    public boolean promptYesNo(String str){
	      return false;
	    }
	    public String getPassphrase(){ return null; }
	    public boolean promptPassphrase(String message){ return true; }
	    public boolean promptPassword(String message){ return false; }
	    
	    public void showMessage(String message){
	      return;
	    }
	}
}
