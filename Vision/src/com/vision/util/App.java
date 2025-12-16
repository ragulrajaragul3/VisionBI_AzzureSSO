package com.vision.util;

import java.net.URISyntaxException;
import java.util.Vector;

import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.parser.UnixFTPEntryParser;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.jcraft.jsch.UserInfo;

/**
 * malczyk.pawel@gmail.com
 *
 */
public class App 
{

	private void listFiles() throws URISyntaxException, JSchException, SftpException {
		
		JSch jsch = new JSch();
//		JSch.setLogger(new JschLogger());
//		setupSftpIdentity(jsch);
		System.out.println(" Connecting... ");
//		Session session = jsch.getSession("c827265", "10.235.5.126");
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
		System.out.println("Connected to SFTP server");

		Channel channel = session.openChannel("sftp");
		channel.connect();
		ChannelSftp sftpChannel = (ChannelSftp) channel;
		
		sftpChannel.cd("");
		
		Vector<LsEntry> directoryEntries = sftpChannel.ls("*.*");
		FTPClientConfig conf1 = new FTPClientConfig("UNIX");
		conf1.setServerTimeZoneId("Africa/Nairobi");
		UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf1);
		for (LsEntry file : directoryEntries) {
			System.out.println(String.format("File - %s", file.getFilename()));
			FTPFile file1= unixFtpEntryParser.parseFTPEntry(file.getLongname());
			System.out.println("file : "+file1);
		}
		sftpChannel.exit();
		session.disconnect();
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

	public static void main(String[] args) throws Exception {
//		App main = new App();
//		main.listFiles();
		String buildLogsDir = args[0]; //"D:\VISION_HOME\build_logs\";
		buildLogsDir = buildLogsDir.replaceAll("\\\\", "/");
		System.out.println(buildLogsDir);
	}
}