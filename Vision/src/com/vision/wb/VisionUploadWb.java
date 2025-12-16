package com.vision.wb;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.PrintStream;
import java.math.BigDecimal;
import java.nio.channels.FileChannel;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.Vector;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPClientConfig;
import org.apache.commons.net.ftp.FTPConnectionClosedException;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.commons.net.ftp.parser.UnixFTPEntryParser;
import org.apache.poi.util.IOUtils;
import org.apache.poi.util.SystemOutLogger;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.util.StringUtils;
import org.springframework.web.context.WebApplicationContext;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.jcraft.jsch.UserInfo;
import com.vision.authentication.SessionContextHolder;
import com.vision.dao.AbstractDao;
import com.vision.dao.AdfSchedulesDao;
import com.vision.dao.BuildSchedulesDao;
import com.vision.dao.VisionUploadDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.CommonUtils;
import com.vision.util.Constants;
import com.vision.util.DeepCopy;
import com.vision.util.ValidationUtil;
import com.vision.vb.AdfSchedulesVb;
import com.vision.vb.BuildSchedulesVb;
import com.vision.vb.FileInfoVb;
import com.vision.vb.VisionUploadVb;
import com.vision.vb.VisionUsersVb;

import net.sf.jftp.net.FtpConnection;
import net.sf.jftp.net.FtpConstants;

public class VisionUploadWb extends AbstractDynaWorkerBean<VisionUploadVb> implements ApplicationContextAware {

	private String cbDir;
	private VisionUploadDao visionUploadDao;
	private int blockSize;
	private String hostName;
	private String userName;
	private String password;
	private String uploadDir;
	private String uploadDirExl;
	private String downloadDir;
	private String buildLogsDir;
	private String timezoneId;
	private String dateFormate;
	private String serverType;
	private String scriptDir;
	private int fileType;
	private char prompt;
	private boolean securedFtp;
	private String knownHostsFileName;
	private String fileExtension;
	private int uploadFileChkIntervel = 30;
	private static final String SERVICE_NAME = "Vision Upload";
	private static final int DIR_TYPE_DOWNLOAD = 1;
	private WebApplicationContext webApplicationContext = null;
	private BuildSchedulesDao buildSchedulesDao;
	private String xlUploadhostName;
	private String xlUploaduserName;
	private String xlUploadpassword;
	private AdfSchedulesDao adfSchedulesDao;

	private String excelUploadServerType = "";
	private String excelDataPathInWindowsSever = "";

	private String processDir;
	private String foderDrive;
	
	private String feedLogsDir = "/home/vision/feedslogs/";

	/*public ExceptionCode doUpload(String fileName, byte[] data) {
		ExceptionCode exceptionCode = null;
		try {
			setUploadDownloadDirFromDB();
			fileName = fileName.toUpperCase(); // Changes done Done by Deepak
												// for Bank One
			String fileExtension = "txt";
			
			 * if(fileName.contains(".XLSX") || fileName.contains(".XLS")){
			 * fileExtension = "xlsx"; setUserName(getXlUploaduserName());
			 * setPassword(getXlUploadpassword());
			 * setHostName(getXlUploadhostName());
			 * setUploadDir(getUploadDirExl()); }
			 
			if (fileName.contains(".XLSX") || fileName.contains(".XLS")) {
				fileExtension = "xlsx";
			}
			if ("W".equalsIgnoreCase(excelUploadServerType)
					&& (fileName.contains(".XLSX") || fileName.contains(".XLS"))) {
				fileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_"
						+ SessionContextHolder.getContext().getVisionId() + "." + fileExtension + "";
				String fileNameWithParh = getExcelDataPathInWindowsSever() + fileName;
				System.out.println("fileName : " + fileNameWithParh);
				File lFile = new File(fileNameWithParh);
				if (lFile.exists()) {
					lFile.delete();
				}
				lFile.createNewFile();
				FileOutputStream fileOuputStream = null;
				fileOuputStream = new FileOutputStream(lFile);
				fileOuputStream.write(data);
				fileOuputStream.flush();
				fileOuputStream.close();

				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
				exceptionCode.setOtherInfo(fileName);
				return exceptionCode;
			} else if (securedFtp) {
				JSch jsch = new JSch();
				jsch.setKnownHosts(getKnownHostsFileName());
				Session session = jsch.getSession(getUserName(), getHostName());
				{ // "interactive" version // can selectively update specified
					// known_hosts file
					// need to implement UserInfo interface
					// MyUserInfo is a swing implementation provided in
					// examples/Sftp.java in the JSch dist
					UserInfo ui = new MyUserInfo();
					session.setUserInfo(ui); // OR non-interactive version.
												// Relies in host key being in
												// known-hosts file
					session.setPassword(getPassword());
				}
				session.setConfig("StrictHostKeyChecking", "no");
				session.connect();
				Channel channel = session.openChannel("sftp");
				channel.connect();
				ChannelSftp sftpChannel = (ChannelSftp) channel;
				fileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_"
						+ SessionContextHolder.getContext().getVisionId() + "." + fileExtension + "";
				sftpChannel.cd(uploadDir);
				InputStream in = new ByteArrayInputStream(data);
				sftpChannel.put(in, fileName);
				sftpChannel.exit();
				channel = session.openChannel("shell");
				OutputStream inputstream_for_the_channel = channel.getOutputStream();
				PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
				channel.connect();
				commander.println("cd " + scriptDir);
				StringBuilder cmd = new StringBuilder();
				if (!"xlsx".equalsIgnoreCase(fileExtension)) {
					if ('/' != uploadDir.charAt(uploadDir.length() - 1)) {
						cmd.append("./remSpecialChar.sh " + uploadDir + "/" + fileName);
					} else {
						cmd.append("./remSpecialChar.sh " + uploadDir + fileName);
					}
				}
				commander.println(cmd);
				commander.println("exit");
				commander.close();
				do {
					Thread.sleep(1000);
				} while (!channel.isEOF());
				session.disconnect();
			} else {
				FTPClient ftpClient = getConnection();
				ftpClient.connect(getHostName());
				boolean response = ftpClient.login(getUserName(), getPassword());
				if (!response) {
					ftpClient.disconnect();
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Upload", "");
					;
					exceptionCode.setResponse(fileName);
					throw new RuntimeCustomException(exceptionCode);
				}
				ftpClient.setFileType(fileType);
				response = ftpClient.changeWorkingDirectory(uploadDir);
				if (!response) {
					ftpClient.disconnect();
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Upload", "");
					;
					exceptionCode.setResponse(fileName);
					throw new RuntimeCustomException(exceptionCode);
				}
				fileName = fileName.toUpperCase();
				fileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_"
						+ SessionContextHolder.getContext().getVisionId() + "." + fileExtension + "";
				InputStream in = new ByteArrayInputStream(data);
				ftpClient.storeFile(fileName, in);
				in.close(); // close the io streams
				ftpClient.disconnect();
			}
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		}
		exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
		exceptionCode.setOtherInfo(fileName);
		return exceptionCode;
	}*/
	
	public ExceptionCode doUpload(String fileName, byte[] data) {
		ExceptionCode exceptionCode = null;
		try {
			setUploadDownloadDirFromDB();
			fileName = fileName.toUpperCase(); // Changes done Done by Deepak
												// for Bank One
			String fileExtension = "txt";
			String uploadDir = "";
			
			System.out.println("******fileName:" + fileName);
			logger.info("******fileName:" + fileName);
			if (fileName.contains(".XLSX") || fileName.contains(".XLS")) {
				fileExtension = "xlsx";
				uploadDir = getUploadDirExl();
			} else {
				uploadDir = getUploadDir();
			}
			
			System.out.println("******uploadDir:" + uploadDir);
			logger.info("******uploadDir:" + uploadDir);
			System.out.println("******uploadDir:" + uploadDir);

			uploadDir = "C:\\app\\xlUpload_Data\\";
			
			System.out.println("******uploadDir:" + uploadDir);
			logger.info("******uploadDir:" + uploadDir);
			fileName = fileName.toUpperCase();
			fileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_"
					+ SessionContextHolder.getContext().getVisionId() + "." + fileExtension + "";
			
			System.out.println("******fileName:" + fileName);
			logger.info("******fileName:" + fileName);
			
			System.out.println("fileName:" + fileName);
			if ('/' != uploadDir.charAt(uploadDir.length() - 1)) {
				fileName = uploadDir + "/" + fileName;
				System.out.println("******fileName:" + fileName);
			} else {
				fileName = uploadDir + fileName;
				System.out.println("#####fileName:" + fileName);
			}
			File lFile = new File(fileName);
			if (lFile.exists()) {
				lFile.delete();
			}
			lFile.createNewFile();
			System.out.println("fileName :" + fileName);
			FileOutputStream fout = new FileOutputStream(fileName);
			fout.write(data);
			fout.close();
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		}
		exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
		exceptionCode.setOtherInfo(fileName);
		return exceptionCode;
	}

	public ExceptionCode getQueryResults(VisionUploadVb vObject) {
		setVerifReqDeleteType(vObject);
		List<VisionUploadVb> collTemp = getScreenDao().getQueryResults(vObject, 1);
		doSetDesctiptionsAfterQuery(collTemp);
		ExceptionCode exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Query",
				"");
		exceptionCode.setOtherInfo(vObject);
		exceptionCode.setResponse(collTemp);
		return exceptionCode;
	}

	public ArrayList getPageLoadValues() {
		List collTemp = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try {
			collTemp = getNumSubTabDao().findActiveNumSubTabsByNumTab(10);
			arrListLocal.add(collTemp);
			return arrListLocal;
		} catch (Exception ex) {
			ex.printStackTrace();
			logger.error("Exception in getting the Page load values.", ex);
			return null;
		}
	}

	public ExceptionCode listFilesFromFtpServer(int dirType, String orderBy) {
		ExceptionCode exceptionCode = null;
		TelnetConnection telnetConnection = null;
		try {
			setUploadDownloadDirFromDB();
			if (isSecuredFtp()) {
				return listFilesFromSFtpServer(dirType, orderBy);
			}
			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			telnetConnection = new TelnetConnection(hostName, userName, password, prompt);
			// telnetConnection.connect(getServerType());
			telnetConnection.connect();
			if (dirType == DIR_TYPE_DOWNLOAD)
				telnetConnection.sendCommand("cd " + downloadDir);
			else
				telnetConnection.sendCommand("cd " + buildLogsDir);
			String responseStr = telnetConnection.sendCommand("ls -ltc ");
			String[] fileEntryArray = responseStr.split("\r\n");
			FTPClientConfig conf = new FTPClientConfig(getServerType());
			conf.setServerTimeZoneId(getTimezoneId());
			UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf);
			List<String> fileEntryList = unixFtpEntryParser
					.preParse(new LinkedList<String>(Arrays.asList(fileEntryArray)));
			List<FTPFile> lfiles = new ArrayList<FTPFile>(fileEntryList.size());
			for (String fileEntry : fileEntryList) {
				FTPFile ftpFile = unixFtpEntryParser.parseFTPEntry(fileEntry);
				if (ftpFile != null)
					lfiles.add(ftpFile);
			}
			for (FTPFile fileName : lfiles) {
				if (fileName.getName().endsWith(".zip") || fileName.getName().endsWith(".tar"))
					continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName.getName());
				fileInfoVb.setSize(formatFileSize(fileName.getSize()));
				if (dirType == 1) {
					// fileInfoVb.setDate(formatDate(fileName));
					lFileList.add(fileInfoVb);
				}
				if (dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "_") > 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if (dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") <= 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if ((dirType == 2 || dirType == 1)
						&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") > 0)) {
					fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
			// exceptionCode.setResponse(createParentChildRelations(createData(),orderBy,dirType));
			exceptionCode.setResponse(createParentChildRelations(lFileList, orderBy, dirType));
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} finally {
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
				telnetConnection = null;
			}
		}
		return exceptionCode;
	}

	// public ExceptionCode listFilesFromSFtpServer(int dirType,String orderBy){
	// ExceptionCode exceptionCode = null;
	// try{
	// setUploadDownloadDirFromDB();
	// JSch jsch = new JSch();
	// jsch.setKnownHosts( getKnownHostsFileName() );
	// Session session = jsch.getSession( getUserName(), getHostName() );
	// { // "interactive" version // can selectively update specified
	// known_hosts file
	// // need to implement UserInfo interface
	// // MyUserInfo is a swing implementation provided in
	// // examples/Sftp.java in the JSch dist
	// UserInfo ui = new MyUserInfo();
	// session.setUserInfo(ui); // OR non-interactive version. Relies in host
	// key being in known-hosts file
	// session.setPassword( getPassword());
	// }
	// session.setConfig("StrictHostKeyChecking", "no");
	// session.connect();
	// Channel channel = session.openChannel( "sftp" );
	// channel.connect();
	// ChannelSftp sftpChannel = (ChannelSftp) channel;
	// if(dirType == DIR_TYPE_DOWNLOAD){
	// sftpChannel.cd(downloadDir);
	// }else{
	// sftpChannel.cd(buildLogsDir);
	// }
	// Vector<ChannelSftp.LsEntry> vtc= sftpChannel.ls("*.*");
	// sftpChannel.disconnect();
	// session.disconnect();
	// List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
	// FTPClientConfig conf = new FTPClientConfig(getServerType());
	// conf.setServerTimeZoneId(getTimezoneId());
	// UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf);
	// List<FTPFile> lfiles = new ArrayList<FTPFile>(vtc.size());
	// for(ChannelSftp.LsEntry lsEntry : vtc) {
	// FTPFile file= unixFtpEntryParser.parseFTPEntry(lsEntry.getLongname());
	// if(file != null)
	// lfiles.add(file);
	// }
	// for(FTPFile fileName:lfiles){
	// if(fileName.getName().endsWith(".zip") ||
	// fileName.getName().endsWith(".tar")) continue;
	// FileInfoVb fileInfoVb = new FileInfoVb();
	// fileInfoVb.setName(fileName.getName());
	// fileInfoVb.setSize(formatFileSize(fileName.getSize()));
	/// * if(dirType == 1){
	// fileInfoVb.setDate(formatDate(fileName));
	// lFileList.add(fileInfoVb);
	// }*/
	// if(dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD") &&
	// StringUtils.countOccurrencesOf(fileInfoVb.getName(),"_")>0)){
	// Calendar cal = new GregorianCalendar();
	// int month = cal.get(Calendar.MONTH)+1;
	// int year = cal.get(Calendar.YEAR);
	// int day = cal.get(Calendar.DAY_OF_MONTH);
	// fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0",
	// 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0",
	// 2)+"-"+year);
	// lFileList.add(fileInfoVb);
	// }else if(dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON") &&
	// StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")<=0)){
	// Calendar cal = new GregorianCalendar();
	// int month = cal.get(Calendar.MONTH)+1;
	// int year = cal.get(Calendar.YEAR);
	// int day = cal.get(Calendar.DAY_OF_MONTH);
	// fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0",
	// 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month), "0",
	// 2)+"-"+year);
	// lFileList.add(fileInfoVb);
	// }else if((dirType == 2 || dirType == 1)&&
	// (StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")>0)){
	// fileInfoVb.setDate(formatDate1(fileName));
	// lFileList.add(fileInfoVb);
	// }
	// }
	// exceptionCode = CommonUtils.getResultObject(SERVICE_NAME,
	// Constants.SUCCESSFUL_OPERATION, "Download", "");
	// exceptionCode.setResponse(createParentChildRelations(lFileList,orderBy,dirType));
	// }
	// catch(FileNotFoundException e){
	// e.printStackTrace();
	// exceptionCode = CommonUtils.getResultObject(SERVICE_NAME,
	// Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
	// throw new RuntimeCustomException(exceptionCode);
	// }
	// catch(IOException e){
	// e.printStackTrace();
	// exceptionCode = CommonUtils.getResultObject(SERVICE_NAME,
	// Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
	// throw new RuntimeCustomException(exceptionCode);
	// }
	// catch (Exception e) {
	// e.printStackTrace();
	// exceptionCode = CommonUtils.getResultObject(SERVICE_NAME,
	// Constants.FILE_UPLOAD_REMOTE_ERROR, "Download", "");;
	// throw new RuntimeCustomException(exceptionCode);
	// }
	// return exceptionCode;
	// }
	private String formatFileSize(long numSize) {
		String strReturn;
		BigDecimal lSize = BigDecimal.valueOf((numSize)).divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
		if (lSize.floatValue() <= 0) {
			lSize = BigDecimal.valueOf(1);
		}
		strReturn = lSize + " KB";
		if (lSize.floatValue() > 1024) {
			lSize = lSize.divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
			strReturn = lSize + " MB";
			if (lSize.floatValue() > 1024) {
				lSize = lSize.divide(BigDecimal.valueOf(1024), 1, BigDecimal.ROUND_HALF_UP);
				strReturn = lSize + " GB";
			}
		}
		return strReturn;
	}

	private String formatDate1(FTPFile fileName) {
		String fileName1 = fileName.getName();
		String year = fileName1.substring(fileName1.length() - 14, fileName1.length() - 10);
		String month = fileName1.substring(fileName1.length() - 9, fileName1.length() - 7);
		String day = fileName1.substring(fileName1.length() - 6, fileName1.length() - 4);
		return CommonUtils.getFixedLength(day, "0", 2) + "-" + CommonUtils.getFixedLength(month, "0", 2) + "-" + year;
	}

	private FTPClient getConnection() throws IOException {
		FTPClient ftpClient = new FTPClient();
		FTPClientConfig conf = new FTPClientConfig(getServerType());
		conf.setServerTimeZoneId(getTimezoneId());
		ftpClient.configure(conf);
		return ftpClient;
	}

	/*
	 * private void setUploadDownloadDirFromDB(){ String uploadLogFilePathFromDB
	 * = getVisionVariableValue("VISION_XLUPL_LOG_FILE_PATH");
	 * if(uploadLogFilePathFromDB != null &&
	 * !uploadLogFilePathFromDB.isEmpty()){ downloadDir =
	 * uploadLogFilePathFromDB; } String uploadDataFilePathFromDB =
	 * getVisionVariableValue("VISION_XLUPL_DATA_FILE_PATH");
	 * if(uploadDataFilePathFromDB != null &&
	 * !uploadDataFilePathFromDB.isEmpty()){ uploadDir =
	 * uploadDataFilePathFromDB; } String buildLogsFilePathFromDB =
	 * getVisionVariableValue("BUILDCRON_LOG_FILE_PATH");
	 * if(buildLogsFilePathFromDB != null &&
	 * !buildLogsFilePathFromDB.isEmpty()){ buildLogsDir =
	 * buildLogsFilePathFromDB; } String scriptPathFromDB =
	 * getVisionVariableValue("BUILDCRON_SCRIPTS_PATH"); if(scriptPathFromDB !=
	 * null && !scriptPathFromDB.isEmpty()){ scriptDir = scriptPathFromDB; }
	 * String uploadFileChkIntervelFromDB =
	 * getVisionVariableValue("VISION_XLUPL_FILE_CHK_INTVL");
	 * if(uploadFileChkIntervelFromDB != null &&
	 * !uploadFileChkIntervelFromDB.isEmpty()){
	 * if(ValidationUtil.isValidId(uploadFileChkIntervelFromDB))
	 * uploadFileChkIntervel = Integer.valueOf(uploadFileChkIntervelFromDB); }
	 * String uploadDataFilePathFromCB =
	 * getVisionVariableValue("VISION_XLCB_DATA_FILE_PATH");
	 * if(uploadDataFilePathFromCB != null &&
	 * !uploadDataFilePathFromCB.isEmpty()){ cbDir = uploadDataFilePathFromCB; }
	 * String excelUploadPathDB = getVisionVariableValue("VISION_XLUPL_PATH");
	 * if(excelUploadPathDB != null && !excelUploadPathDB.isEmpty()){
	 * uploadDirExl = excelUploadPathDB; } String excelDataPathInWindowsSeverDB
	 * = getVisionVariableValue("EXCEL_DATA_PATH_IN_WINDOWS_SEVER");
	 * if(excelDataPathInWindowsSeverDB != null &&
	 * !excelDataPathInWindowsSeverDB.isEmpty()){ excelDataPathInWindowsSever =
	 * excelDataPathInWindowsSeverDB; } }
	 */
	public ExceptionCode insertRecord(ExceptionCode pRequestCode, List<VisionUploadVb> vObjects) {
		ExceptionCode exceptionCode = null;
		DeepCopy<VisionUploadVb> deepCopy = new DeepCopy<VisionUploadVb>();
		List<VisionUploadVb> clonedObject = null;
		VisionUploadVb vObject = null;
		try {
			setAtNtValues(vObjects);
			vObject = (VisionUploadVb) pRequestCode.getOtherInfo();
			setVerifReqDeleteType(vObject);
			clonedObject = deepCopy.copyCollection(vObjects);
			doFormateData(vObjects);
			// exceptionCode = doValidate(vObject, vObjects);
			if (exceptionCode != null && exceptionCode.getErrorMsg() != "") {
				return exceptionCode;
			}
			exceptionCode = getScreenDao().doInsertRecord(vObjects);
			exceptionCode.setOtherInfo(vObject);
			exceptionCode.setResponse(vObjects);
			return exceptionCode;
		} catch (RuntimeCustomException rex) {
			logger.error("Insert Exception " + rex.getCode().getErrorMsg());
			exceptionCode = rex.getCode();
			exceptionCode.setResponse(clonedObject);
			exceptionCode.setOtherInfo(vObject);
			return exceptionCode;
		}
	}

	private BufferedInputStream downloadFilesFromFTP(String pFileNames, int dirType) {
		BufferedInputStream bufferedInputStream = null;
		TelnetConnection telnetConnection = null;
		String[] fileNames = pFileNames.split(" @- ");
		setUploadDownloadDirFromDB();
		FTPClient ftpClient = null;
		try {
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				ftpClient.disconnect();
				throw new FTPConnectionClosedException("Unable to connect to Remote Computer");
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			if (dirType == DIR_TYPE_DOWNLOAD)
				response = ftpClient.changeWorkingDirectory(downloadDir);
			else
				response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				ftpClient.disconnect();
				throw new FTPConnectionClosedException("Unable to connect to Remote Computer");
			}
			if (fileNames.length == 1) {
				bufferedInputStream = new BufferedInputStream(ftpClient.retrieveFileStream(fileNames[0]));
			} else if (fileNames.length > 1) {
				telnetConnection = new TelnetConnection(hostName, userName, password, prompt);
				telnetConnection.connect();
				if (dirType == DIR_TYPE_DOWNLOAD)
					telnetConnection.sendCommand("cd " + downloadDir);
				else
					telnetConnection.sendCommand("cd " + buildLogsDir);
				// for(int i=0;i<fileNames.length;i++){
				for (int i = 0; i < fileNames.length; i++) {
					telnetConnection.sendCommand("echo " + fileNames[i] + " >> example.txt");
				}
				telnetConnection.sendCommand("tar cvf logs.tar `cat example.txt`");
				telnetConnection.sendCommand("rm example.txt");
				ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
				if (dirType == DIR_TYPE_DOWNLOAD)
					response = ftpClient.changeWorkingDirectory(downloadDir);
				else
					response = ftpClient.changeWorkingDirectory(buildLogsDir);
				if (!response) {
					ftpClient.disconnect();
					throw new FTPConnectionClosedException();
				}
				bufferedInputStream = new BufferedInputStream(ftpClient.retrieveFileStream("logs.tar"));
			} else {
				throw new FileNotFoundException("File not found on the Server.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (ftpClient != null && ftpClient.isConnected()) {
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
				ftpClient = null;
			}
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
			}
		}
		return bufferedInputStream;
	}

	public BufferedInputStream downloadFilesFromSFTP(String pFileNames, int dirType) {
		BufferedInputStream bufferedInputStream = null;
		String[] fileNames = pFileNames.split(" @- ");
		setUploadDownloadDirFromDB();
		Session session = null;
		try {
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			session = jsch.getSession(getUserName(), getHostName());
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			if (dirType == DIR_TYPE_DOWNLOAD)
				sftpChannel.cd(downloadDir);
			else
				sftpChannel.cd(buildLogsDir);
			if (fileNames.length == 1) {
				try {
					InputStream ins = sftpChannel.get(fileNames[0]);
					bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
				} catch (SftpException e) {
				}
			} else if (fileNames.length > 1) {
				channel = session.openChannel("shell");
				OutputStream inputstream_for_the_channel = channel.getOutputStream();
				PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
				channel.connect();
				if (dirType == DIR_TYPE_DOWNLOAD)
					commander.println("cd " + downloadDir + "\n");
				else
					commander.println("cd " + buildLogsDir + "\n");
				// for(int i=0;i<fileNames.length;i++){
				for (int i = 0; i < fileNames.length; i++) {
					commander.println("echo " + fileNames[i] + " >> example.txt" + "\n");
				}
				commander.println("tar cvf logs.tar `cat example.txt`" + "\n");
				commander.println("rm example.txt");
				commander.println("exit");
				commander.close();
				do {
					Thread.sleep(1000);
				} while (!channel.isEOF());
				try {
					InputStream ins = sftpChannel.get("logs.tar");
					bufferedInputStream = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
				} catch (SftpException ex) {
				}
			} else {
				throw new FileNotFoundException("File not found on the Server.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (session != null && session.isConnected()) {
				session.disconnect();
			}
		}
		return bufferedInputStream;
	}

	@Deprecated
	public ExceptionCode downloadFiles(List<FileInfoVb> pFileList, int dirType) {
		String lFileList = "";
		FtpConnection ftpConnection = null;
		ExceptionCode exceptionCode = null;
		TelnetConnection telnetConnection = null;
		FileInfoVb lFileVb = new FileInfoVb();
		if (pFileList == null || pFileList.size() < 0) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		}
		if (pFileList.size() > 1) {
			try {
				setUploadDownloadDirFromDB();
				telnetConnection = new TelnetConnection(hostName, userName, password, prompt);
				if (FTPClientConfig.SYST_NT.equalsIgnoreCase(getServerType())) {
					telnetConnection.connect();
					for (FileInfoVb lFileInfoVb : pFileList) {
						lFileList += "\"D:\\Vision Documents\\FtpDrops\\xlupload_logs\\" + lFileInfoVb.getName()
								+ "\" ";
					}
					telnetConnection.sendCommand("del \"D:\\Vision Documents\\FtpDrops\\xlupload_logs\\logs.zip\"");
					telnetConnection.sendCommand(
							"zip \"D:\\Vision Documents\\FtpDrops\\xlupload_logs\\logs.zip\" " + lFileList);
					ftpConnection = new FtpConnection(getHostName());
					int response = ftpConnection.login(getUserName(), getPassword());
					if (response != FtpConstants.LOGIN_OK) {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
					boolean cdResponse;
					if (dirType == DIR_TYPE_DOWNLOAD)
						cdResponse = ftpConnection.chdir(downloadDir);
					else
						cdResponse = ftpConnection.chdir(buildLogsDir);
					if (!cdResponse) {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
					ftpConnection.binary();
					InputStream input = ftpConnection.getDownloadInputStream("logs.zip");
					if (input != null) {
						ByteArrayOutputStream buffer = new ByteArrayOutputStream();
						int nRead;
						byte[] data = new byte[16384];
						while ((nRead = input.read(data, 0, data.length)) != -1) {
							buffer.write(data, 0, nRead);
						}
						buffer.flush();
						byte[] totalData = buffer.toByteArray();
						buffer.close();
						lFileVb.setData(totalData);
						lFileVb.setSize(totalData.length + "");
						lFileVb.setName("logs.zip");
						input.close();
					} else {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
				} else {
					for (FileInfoVb lFileInfoVb : pFileList) {
						lFileList += lFileInfoVb.getName() + " ";
					}
					telnetConnection.connect();
					if (dirType == DIR_TYPE_DOWNLOAD)
						telnetConnection.sendCommand("cd " + downloadDir);
					else
						telnetConnection.sendCommand("cd " + buildLogsDir);

					StringBuffer tmp = new StringBuffer();
					for (FileInfoVb tepFileVb : pFileList) {
						if (tmp.length() > 255) {
							telnetConnection.sendCommand("echo " + tmp.toString().trim() + " >> example.txt");
							tmp = new StringBuffer();
						}
						tmp.append(tepFileVb.getName() + " ");
					}
					telnetConnection.sendCommand("tar cvf logs.tar `cat example.txt | tr \" \" \"\n\"`");

					ftpConnection = new FtpConnection(getHostName());
					int response = ftpConnection.login(getUserName(), getPassword());
					if (response != FtpConstants.LOGIN_OK) {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
					boolean cdResponse;
					if (dirType == DIR_TYPE_DOWNLOAD)
						cdResponse = ftpConnection.chdir(downloadDir);
					else
						cdResponse = ftpConnection.chdir(buildLogsDir);
					if (!cdResponse) {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
					ftpConnection.binary();
					InputStream input = ftpConnection.getDownloadInputStream("logs.tar");
					if (input != null) {
						ByteArrayOutputStream buffer = new ByteArrayOutputStream();
						int nRead;
						byte[] data = new byte[16384];
						while ((nRead = input.read(data, 0, data.length)) != -1) {
							buffer.write(data, 0, nRead);
						}
						buffer.flush();
						byte[] totalData = buffer.toByteArray();
						buffer.close();
						lFileVb.setData(totalData);
						lFileVb.setSize(totalData.length + "");
						lFileVb.setName("logs.tar");
						input.close();
					} else {
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
								"Download", "");
						;
						throw new RuntimeCustomException(exceptionCode);
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
						"Download", "");
				;
				throw new RuntimeCustomException(exceptionCode);
			} finally {
				if (telnetConnection != null && telnetConnection.isConnected()) {
					telnetConnection.disconnect();
					telnetConnection = null;
				}
				if (ftpConnection != null)
					ftpConnection.disconnect();
			}
		} else {
			try {
				setUploadDownloadDirFromDB();
				ftpConnection = new FtpConnection(getHostName());
				int response = ftpConnection.login(getUserName(), getPassword());
				if (response != FtpConstants.LOGIN_OK) {
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Download", "");
					;
					throw new RuntimeCustomException(exceptionCode);
				}
				boolean cdResponse;
				if (dirType == DIR_TYPE_DOWNLOAD)
					cdResponse = ftpConnection.chdir(downloadDir);
				else
					cdResponse = ftpConnection.chdir(buildLogsDir);
				if (!cdResponse) {
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Download", "");
					;
					throw new RuntimeCustomException(exceptionCode);
				}
				ftpConnection.binary();
				InputStream input = ftpConnection.getDownloadInputStream(pFileList.get(0).getName());
				if (input != null) {
					ByteArrayOutputStream buffer = new ByteArrayOutputStream();
					int nRead;
					byte[] data = new byte[16384];
					while ((nRead = input.read(data, 0, data.length)) != -1) {
						buffer.write(data, 0, nRead);
					}
					buffer.flush();
					byte[] totalData = buffer.toByteArray();
					buffer.close();
					lFileVb.setData(totalData);
					lFileVb.setSize(totalData.length + "");
					lFileVb.setName(pFileList.get(0).getName());
					input.close();
				} else {
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Download", "");
					;
					throw new RuntimeCustomException(exceptionCode);
				}
			} catch (Exception e) {
				e.printStackTrace();
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
						"Download", "");
				;
				throw new RuntimeCustomException(exceptionCode);
			} finally {
				if (ftpConnection != null)
					ftpConnection.disconnect();

			}
		}
		exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
		exceptionCode.setResponse(lFileVb);
		return exceptionCode;
	}

	protected ExceptionCode doValidate(VisionUploadVb pObject, List<VisionUploadVb> vObjects) {
		ExceptionCode exceptionCode = null;
		long currentUser = SessionContextHolder.getContext().getVisionId();
		FTPClient ftpClient;
		try {
			if (isSecuredFtp()) {
				return doValidateSFtp(pObject, vObjects);
			}
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				ftpClient.disconnect();
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Add",
						"");
				;
				throw new RuntimeCustomException(exceptionCode);
			}
			ftpClient.setFileType(fileType);
			response = ftpClient.changeWorkingDirectory(uploadDir);
			if (!response) {
				ftpClient.disconnect();
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Add",
						"");
				;
				throw new RuntimeCustomException(exceptionCode);
			}
			long maxIntervel = 0;
			for (VisionUploadVb lVUploadVb : vObjects) {
				if (lVUploadVb.isChecked()) {
					setVerifReqDeleteType(lVUploadVb);
					int countOfUplTables = getVisionUploadDao().getCountOfUploadTables(lVUploadVb);
					lVUploadVb.setMaker(currentUser);
					if (countOfUplTables <= 0) {
						String strErrorDesc = "No sufficient privileges to upload for the Table["
								+ lVUploadVb.getTableName() + "]";
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.WE_HAVE_ERROR_DESCRIPTION,
								"Insert", strErrorDesc);
						throw new RuntimeCustomException(exceptionCode);
					}
					FTPFile file = isFileExists(lVUploadVb.getFileName().toUpperCase() + "_" + currentUser + ".txt",
							ftpClient);
					if (file == null) {
						String strErrorDesc = lVUploadVb.getFileName()
								+ ".txt does not exists. Please upload the file first.";
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.WE_HAVE_ERROR_DESCRIPTION,
								"Insert", strErrorDesc);
						throw new RuntimeCustomException(exceptionCode);
					}
					maxIntervel = Math.max(
							(((System.currentTimeMillis() / 1000) - file.getTimestamp().getTimeInMillis()) / 60),
							maxIntervel);
				}
			}
			if (maxIntervel >= uploadFileChkIntervel && pObject.getCheckUploadInterval() == false) {
				String strErrorDesc = "Upload file(s) is more than " + uploadFileChkIntervel
						+ " mins old. Do you want to continue with upload?";
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.WE_HAVE_ERROR_DESCRIPTION, "Insert",
						strErrorDesc);
				throw new RuntimeCustomException(exceptionCode);
			}
			ftpClient.disconnect();
		} catch (IOException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Add", "");
			;
			throw new RuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	protected ExceptionCode doValidateSFtp(VisionUploadVb pObject, List<VisionUploadVb> vObjects) {
		ExceptionCode exceptionCode = null;
		long currentUser = SessionContextHolder.getContext().getVisionId();
		try {
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			Session session = jsch.getSession(getUserName(), getHostName());
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(uploadDir);
			long maxIntervel = 0;
			for (VisionUploadVb lVUploadVb : vObjects) {
				if (lVUploadVb.isChecked()) {
					setVerifReqDeleteType(lVUploadVb);
					int countOfUplTables = getVisionUploadDao().getCountOfUploadTables(lVUploadVb);
					lVUploadVb.setMaker(currentUser);
					if (countOfUplTables <= 0) {
						String strErrorDesc = "No sufficient privileges to upload for the Table["
								+ lVUploadVb.getTableName() + "]";
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.WE_HAVE_ERROR_DESCRIPTION,
								"Insert", strErrorDesc);
						throw new RuntimeCustomException(exceptionCode);
					}
					ChannelSftp.LsEntry entry = isFileExists(
							lVUploadVb.getFileName().toUpperCase() + "_" + currentUser + ".txt", sftpChannel);
					if (entry == null) {
						String strErrorDesc = lVUploadVb.getFileName()
								+ ".txt does not exists. Please upload the file first.";
						exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.WE_HAVE_ERROR_DESCRIPTION,
								"Insert", strErrorDesc);
						throw new RuntimeCustomException(exceptionCode);
					}
					maxIntervel = Math.max((((System.currentTimeMillis() / 1000) - entry.getAttrs().getMTime()) / 60),
							maxIntervel);
				}
			}
			if (maxIntervel >= uploadFileChkIntervel && pObject.getCheckUploadInterval() == false) {
				String strErrorDesc = "Upload file(s) is more than " + uploadFileChkIntervel
						+ " mins old. Do you want to continue with upload?";
				exceptionCode = new ExceptionCode();
				exceptionCode.setErrorSevr("W");
				exceptionCode.setErrorCode(Constants.WE_HAVE_ERROR_DESCRIPTION);
				exceptionCode.setErrorMsg(strErrorDesc);
				throw new RuntimeCustomException(exceptionCode);
			}
			sftpChannel.disconnect();
			session.disconnect();
		} catch (SftpException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Add", "");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (JSchException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Add", "");
			;
			throw new RuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	private List<FileInfoVb> createParentChildRelations(List<FileInfoVb> legalTreeList, String orderBy, int dirType)
			throws IOException {
		List<FileInfoVb> lResult = new ArrayList<FileInfoVb>(0);
		Set set = new HashSet<FileInfoVb>();
		// Top Roots are added.
		for (FileInfoVb fileVb : legalTreeList) {
			if ("Date".equalsIgnoreCase(orderBy)) {
				// String date =
				// fileVb.getName().substring(fileVb.getName().length()-14,
				// fileVb.getName().length()-4);
				if (fileVb.getDate() != null && fileVb.getDate() != "") {
					set.add(fileVb.getDate());
				}
			} else {
				String fileNeme = "";
				if (dirType == 2) {
					int cout = StringUtils.countOccurrencesOf(fileVb.getName(), "_");
					if (cout == 0) {
						int cout1 = StringUtils.countOccurrencesOf(fileVb.getName(), "-");
						if (cout1 == 0)
							fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 4);
						else
							fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 15);
					} else if (cout > 1)
						fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 21);
				} else {
					int cout = StringUtils.countOccurrencesOf(fileVb.getName(), "_");
					if (cout == 1) {
						fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 4);
					} else if (cout > 1) {
						fileNeme = fileVb.getName().substring(0, fileVb.getName().length() - 20);
					}
				}
				if (fileNeme != null && fileNeme.length() > 0) {
					set.add(fileNeme);
				}
			}
		}
		for (Iterator iterator = set.iterator(); iterator.hasNext();) {
			String date = (String) iterator.next();
			FileInfoVb fileVb = new FileInfoVb();
			fileVb.setDescription(date);
			lResult.add(fileVb);
		}
		// For each top node add all child's and to that child's add sub child's
		// recursively.
		for (FileInfoVb legalVb : lResult) {
			addChilds(legalVb, legalTreeList, orderBy, dirType);
		}
		if ("Date".equalsIgnoreCase(orderBy)) {
			final SimpleDateFormat dtF = new SimpleDateFormat("dd-MM-yyyy");
			// set the empty lists to null. this is required for UI to display
			// the leaf nodes properly.
			Collections.sort(lResult, new Comparator<FileInfoVb>() {
				public int compare(FileInfoVb m1, FileInfoVb m2) {
					try {
						return dtF.parse(m1.getDescription()).compareTo(dtF.parse(m2.getDescription()));
					} catch (ParseException e) {
						return 0;
					}
				}
			});
			Collections.reverse(lResult);
		} else {
			Collections.sort(lResult, new Comparator<FileInfoVb>() {
				public int compare(FileInfoVb m1, FileInfoVb m2) {
					return m1.getDescription().compareTo(m2.getDescription());
				}
			});
		}
		return lResult;
	}

	public void addChilds(FileInfoVb vObject, List<FileInfoVb> legalTreeListCopy, String orderBy, int dirType) {
		for (FileInfoVb fileTreeVb : legalTreeListCopy) {
			if ("Date".equalsIgnoreCase(orderBy)) {
				// String date =
				// fileTreeVb.getName().substring(fileTreeVb.getName().length()-14,
				// fileTreeVb.getName().length()-4);
				if (vObject.getDescription().equalsIgnoreCase(fileTreeVb.getDate())) {
					if (vObject.getChildren() == null) {
						vObject.setChildren(new ArrayList<FileInfoVb>(0));
					}
					fileTreeVb.setDescription(fileTreeVb.getName());
					vObject.getChildren().add(fileTreeVb);
				}
			} else {
				String fileNeme = "";
				if (dirType == 2) {
					int cout = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "_");
					if (cout == 0) {
						int cout1 = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "-");
						if (cout1 == 0)
							fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 4);
						else
							fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 15);
					} else if (cout > 1)
						fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 21);
				} else {
					int cout = StringUtils.countOccurrencesOf(fileTreeVb.getName(), "_");
					if (cout == 1) {
						fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 4);
					} else if (cout > 1) {
						fileNeme = fileTreeVb.getName().substring(0, fileTreeVb.getName().length() - 20);
					}
				}
				if (vObject.getDescription().equalsIgnoreCase(fileNeme)) {
					if (vObject.getChildren() == null) {
						vObject.setChildren(new ArrayList<FileInfoVb>(0));
					}
					fileTreeVb.setDescription(fileTreeVb.getName());
					vObject.getChildren().add(fileTreeVb);
				}
			}
		}
	}

	// public ExceptionCode fileDownload(int dirType, String fileNames, String
	// strBuildNumber, String strBuild){
	// ExceptionCode exceptionCode=null;
	// try{
	// String filePath = System.getProperty("java.io.tmpdir");
	// if(!ValidationUtil.isValid(filePath)){
	// filePath = System.getenv("TMP");
	// }
	// if(ValidationUtil.isValid(filePath)){
	// filePath = filePath + File.separator;
	// }
	// System.out.print("File Path:"+ filePath);
	// if(dirType == 3){
	// BufferedInputStream in= null;
	// File file = null;
	// FileOutputStream fos = null;
	// String extension = "";
	// FileInfoVb fileInfoVb = new FileInfoVb();
	// BuildSchedulesVb buildSchedulesVb =
	// getBuildSchedulesDao().getQueryResultsForDetails(strBuildNumber,
	// strBuild);
	// String startTime = buildSchedulesVb.getStartTime();
	// String status = buildSchedulesVb.getBuildScheduleStatus();
	// if(startTime != null && !startTime.isEmpty() &&
	// ("E".equalsIgnoreCase(status) ||"I".equalsIgnoreCase(status))){
	// if(startTime.indexOf(" ") >0){
	// startTime = startTime.substring(0,startTime.indexOf(" "));
	// }
	// startTime = startTime.substring(6)+ "-" + startTime.substring(3, 5) + "-"
	// + startTime.substring(0 , 2);
	// if("ZZ".equalsIgnoreCase(buildSchedulesVb.getCountry()) &&
	// buildSchedulesDao.checkExpandFlagFor(buildSchedulesVb) >0){
	// StringBuffer fileName = new StringBuffer();
	// fileName.append(buildSchedulesVb.getBuild()).append("_")
	// .append(buildSchedulesVb.getCountry()).append("_")
	// .append(buildSchedulesVb.getLeBook()).append("_")
	// .append(startTime).append(".zip");
	// StringBuffer command = new StringBuffer();
	// command.append(buildSchedulesVb.getBuild()).append("_")
	// .append("*").append("_")
	// .append(startTime).append(".log");
	// fileInfoVb= new FileInfoVb();
	// fileInfoVb.setName(fileName.toString());
	// in = getLogFiles(fileInfoVb, command.toString());
	// file = new File(filePath + fileInfoVb.getName());
	// fos = new FileOutputStream(file);
	// }else{
	// StringBuffer fileName = new StringBuffer();
	// fileName.append(buildSchedulesVb.getBuild()).append("_")
	// .append(buildSchedulesVb.getCountry()).append("_")
	// .append(buildSchedulesVb.getLeBook()).append("_")
	// .append(startTime).append(".log");
	// extension = ".txt";
	// fileInfoVb.setName(fileName.toString());
	// in = getLogFile(fileInfoVb);
	// file = new File(filePath+fileInfoVb.getName()+extension);
	// fos = new FileOutputStream(file);
	// }
	// int bit = 4096;
	// while((bit) >= 0){
	// bit = in.read();
	// fos.write(bit);
	// }
	// fos.close();
	// exceptionCode = CommonUtils.getResultObject("", 1, "", "");
	// exceptionCode.setResponse(1);
	// exceptionCode.setRequest(fileInfoVb.getName()+extension);
	// in.close();
	// }else{
	// exceptionCode = CommonUtils.getResultObject("",
	// Constants.ERRONEOUS_OPERATION, "", "");
	// exceptionCode.setResponse(1);
	// }
	// }else{
	// BufferedInputStream in= null;
	// File file = null;
	// FileOutputStream fos = null;
	// String fName = "";
	// int number = 0;
	// //fileNames = fileNames.substring(0,fileNames.length()-4);
	// String[] arrFileNames = fileNames.split(" @- ");
	// if(arrFileNames.length == 1){
	// fName = arrFileNames[0]+".txt";
	// file = new File(filePath+fName);
	// fos = new FileOutputStream(file);
	// if(isSecuredFtp())
	// in = downloadFilesFromSFTP(fileNames, dirType);
	// else
	// in = downloadFilesFromFTP(fileNames, dirType);
	// number = 1;
	// }else if(arrFileNames.length != 1){
	// if(isSecuredFtp())
	// in = downloadFilesFromSFTP(fileNames, dirType);
	// else
	// in = downloadFilesFromFTP(fileNames, dirType);
	// file = new File(filePath+"logs.tar");
	// fos = new FileOutputStream(file);
	// fName = "logs.tar";
	// number = 2;
	// }else{
	// throw new FileNotFoundException("File not found on the Server.");
	// }
	// int bit = 4096;
	// while((bit) >= 0){
	// bit = in.read();
	// fos.write(bit);
	// }
	// in.close();
	// fos.close();
	// exceptionCode = CommonUtils.getResultObject("", 1, "", "");
	// exceptionCode.setRequest(fName);
	// exceptionCode.setResponse(number);
	// }
	// }catch (Exception e) {
	// e.printStackTrace();
	// }
	// return exceptionCode;
	// }
	public BufferedInputStream getLogFile(FileInfoVb fileInfoVb) {
		FTPClient ftpClient = null;
		BufferedInputStream input = null;
		try {
			setUploadDownloadDirFromDB();
			if (isSecuredFtp()) {
				return getLogFileFromSFTP(fileInfoVb);
			}
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			input = new BufferedInputStream(ftpClient.retrieveFileStream(fileInfoVb.getName()));
			if (input == null) {
				input = new BufferedInputStream(ftpClient.retrieveFileStream("BUILDCRON.log"));
				fileInfoVb.setName("BUILDCRON.log");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (ftpClient != null)
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
		return input;
	}

	public BufferedInputStream getLogFileFromSFTP(FileInfoVb fileInfoVb) {
		BufferedInputStream input = null;
		Session session = null;
		try {
			setUploadDownloadDirFromDB();
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			session = jsch.getSession(getUserName(), getHostName());
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(buildLogsDir);
			try {
				InputStream ins = sftpChannel.get(fileInfoVb.getName());
				input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
			} catch (SftpException ex) {
				try {
					if (input == null) {
						InputStream ins = sftpChannel.get("BUILDCRON.log");
						input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
						fileInfoVb.setName("BUILDCRON.log");
					}
				} catch (SftpException ex1) {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (session != null)
				session.disconnect();
		}
		return input;
	}

	public BufferedInputStream getLogFilesFromSFTP(FileInfoVb fileInfoVb, String command) {
		BufferedInputStream input = null;
		Session session = null;
		Channel shellChannel = null;
		try {
			setUploadDownloadDirFromDB();
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			session = jsch.getSession(getUserName(), getHostName());
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();

			shellChannel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = shellChannel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			shellChannel.connect();
			commander.println("cd " + buildLogsDir);
			commander.println("tar -cvf " + fileInfoVb.getName() + " " + command);
			commander.println("exit");
			commander.close();
			do {
				Thread.sleep(1000);
			} while (!shellChannel.isEOF());
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(buildLogsDir);
			try {
				InputStream ins = sftpChannel.get(fileInfoVb.getName());
				input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
			} catch (SftpException exp) {
				try {
					InputStream ins = sftpChannel.get("BUILDCRON.log");
					input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
					fileInfoVb.setName("BUILDCRON.log");
				} catch (SftpException ex) {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (session != null)
				session.disconnect();
		}
		return input;
	}

	public BufferedInputStream getLogFiles(FileInfoVb fileInfoVb, String command) {
		FTPClient ftpClient = null;
		TelnetConnection telnetConnection = null;
		BufferedInputStream input = null;
		try {
			setUploadDownloadDirFromDB();
			if (isSecuredFtp()) {
				return getLogFilesFromSFTP(fileInfoVb, command);
			}
			telnetConnection = new TelnetConnection(hostName, userName, password, prompt);
			telnetConnection.connect();
			telnetConnection.sendCommand("cd " + buildLogsDir);
			telnetConnection.sendCommand("tar -cvf " + fileInfoVb.getName() + " " + command);
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			input = new BufferedInputStream(ftpClient.retrieveFileStream(fileInfoVb.getName()));
			if (input == null) {
				input = new BufferedInputStream(ftpClient.retrieveFileStream("BUILDCRON.log"));
				fileInfoVb.setName("BUILDCRON.log");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (ftpClient != null)
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
			}
		}
		return input;
	}

	private FTPFile isFileExists(String strFileName, FTPClient ftpClient) throws IOException {
		FTPFile[] tmp = ftpClient.listFiles(strFileName);
		if (tmp != null && tmp.length > 0)
			return tmp[0];
		return null;
	}

	private ChannelSftp.LsEntry isFileExists(String strFileName, ChannelSftp ftpClient) throws SftpException {
		try {
			Vector<ChannelSftp.LsEntry> lvec = ftpClient.ls(strFileName);
			return (lvec != null && lvec.size() > 0) ? lvec.get(0) : null;
		} catch (SftpException e) {
		}
		return null;
	}

	@Override
	protected AbstractDao<VisionUploadVb> getScreenDao() {
		return visionUploadDao;
	}

	@Override
	protected void setAtNtValues(VisionUploadVb object) {
		object.setUploadStatusNt(10);
	}

	@Override
	protected void setVerifReqDeleteType(VisionUploadVb object) {
		object.setVerificationRequired(false);
		object.setStaticDelete(false);
	}

	public VisionUploadDao getVisionUploadDao() {
		return visionUploadDao;
	}

	public void setVisionUploadDao(VisionUploadDao visionUploadDao) {
		this.visionUploadDao = visionUploadDao;
	}

	public String getHostName() {
		return hostName;
	}

	public void setHostName(String hostName) {
		this.hostName = hostName;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getUploadDir() {
		return uploadDir;
	}

	public void setUploadDir(String uploadDir) {
		this.uploadDir = uploadDir;
	}

	public String getDownloadDir() {
		return downloadDir;
	}

	public void setDownloadDir(String downloadDir) {
		this.downloadDir = downloadDir;
	}

	public int getBlockSize() {
		return blockSize;
	}

	public void setBlockSize(int blockSize) {
		this.blockSize = blockSize;
	}

	public String getTimezoneId() {
		return timezoneId;
	}

	public void setTimezoneId(String timezoneId) {
		this.timezoneId = timezoneId;
	}

	public String getDateFormate() {
		return dateFormate;
	}

	public void setDateFormate(String dateFormate) {
		this.dateFormate = dateFormate;
	}

	public String getServerType() {
		return serverType;
	}

	public void setServerType(String serverType) {
		this.serverType = serverType;
	}

	public String getBuildLogsDir() {
		return buildLogsDir;
	}

	public void setBuildLogsDir(String buildLogsDir) {
		this.buildLogsDir = buildLogsDir;
	}

	public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
		this.webApplicationContext = (WebApplicationContext) applicationContext;
	}

	public BuildSchedulesDao getBuildSchedulesDao() {
		return buildSchedulesDao;
	}

	public String getScriptDir() {
		return scriptDir;
	}

	public void setScriptDir(String scriptDir) {
		this.scriptDir = scriptDir;
	}

	public void setBuildSchedulesDao(BuildSchedulesDao buildSchedulesDao) {
		this.buildSchedulesDao = buildSchedulesDao;
	}

	public boolean isSecuredFtp() {
		return securedFtp;
	}

	public void setSecuredFtp(boolean securedFtp) {
		this.securedFtp = securedFtp;
	}

	public WebApplicationContext getWebApplicationContext() {
		return webApplicationContext;
	}

	public void setWebApplicationContext(WebApplicationContext webApplicationContext) {
		this.webApplicationContext = webApplicationContext;
	}

	public String getKnownHostsFileName() {
		return knownHostsFileName;
	}

	public void setKnownHostsFileName(String knownHostsFileName) {
		this.knownHostsFileName = knownHostsFileName;
	}

	public class MyUserInfo implements UserInfo {
		public String getPassword() {
			return password;
		}

		public boolean promptYesNo(String str) {
			return false;
		}

		public String getPassphrase() {
			return null;
		}

		public boolean promptPassphrase(String message) {
			return true;
		}

		public boolean promptPassword(String message) {
			return false;
		}

		public void showMessage(String message) {
			return;
		}
	}

	public char getPrompt() {
		return prompt;
	}

	public void setPrompt(char prompt) {
		this.prompt = prompt;
	}

	public int getFileType() {
		return fileType;
	}

	public void setFileType(int fileType) {
		this.fileType = fileType;
	}

	public String getFileExtension() {
		return fileExtension;
	}

	public void setFileExtension(String fileExtension) {
		this.fileExtension = fileExtension;
	}

	public String getXlUploadhostName() {
		return xlUploadhostName;
	}

	public void setXlUploadhostName(String xlUploadhostName) {
		this.xlUploadhostName = xlUploadhostName;
	}

	public String getXlUploaduserName() {
		return xlUploaduserName;
	}

	public void setXlUploaduserName(String xlUploaduserName) {
		this.xlUploaduserName = xlUploaduserName;
	}

	public String getXlUploadpassword() {
		return xlUploadpassword;
	}

	public void setXlUploadpassword(String xlUploadpassword) {
		this.xlUploadpassword = ValidationUtil.passwordDecrypt(xlUploadpassword);
		System.out.println("Password :"+xlUploadpassword);
	}

	public String getUploadDirExl() {
		return uploadDirExl;
	}

	public void setUploadDirExl(String uploadDirExl) {
		this.uploadDirExl = uploadDirExl;
	}

	public ExceptionCode doTemplateUpload(String fileName, byte[] data) {
		ExceptionCode exceptionCode = null;
		File lfile = null;
		FileChannel source = null;
		FileChannel destination = null;
		try {
			setUploadDownloadDirFromDB();
			if (securedFtp) {
				JSch jsch = new JSch();
				jsch.setKnownHosts(getKnownHostsFileName());
				Session session = jsch.getSession(getUserName(), getHostName());
				{ // "interactive" version // can selectively update specified
					// known_hosts file
					// need to implement UserInfo interface
					// MyUserInfo is a swing implementation provided in
					// examples/Sftp.java in the JSch dist
					UserInfo ui = new MyUserInfo();
					session.setUserInfo(ui); // OR non-interactive version.
												// Relies in host key being in
												// known-hosts file
					session.setPassword(getPassword());
				}
				session.setConfig("StrictHostKeyChecking", "no");
				session.connect();
				Channel channel = session.openChannel("sftp");
				channel.connect();
				ChannelSftp sftpChannel = (ChannelSftp) channel;
				fileName = fileName.toUpperCase();
				sftpChannel.cd(cbDir);
				InputStream in = new ByteArrayInputStream(data);
				sftpChannel.put(in, fileName);
				sftpChannel.exit();
				channel = session.openChannel("shell");
				OutputStream inputstream_for_the_channel = channel.getOutputStream();
				PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
				channel.connect();
				commander.println("cd " + scriptDir);
				StringBuilder cmd = new StringBuilder();
				commander.println(cmd);
				commander.println("exit");
				commander.close();
				do {
					Thread.sleep(1000);
				} while (!channel.isEOF());
				session.disconnect();
			} else {
				FTPClient ftpClient = getConnection();
				ftpClient.connect(getHostName());
				boolean response = ftpClient.login(getUserName(), getPassword());
				if (!response) {
					ftpClient.disconnect();
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Upload", "");
					;
					exceptionCode.setResponse(fileName);
					throw new RuntimeCustomException(exceptionCode);
				}
				ftpClient.setFileType(fileType);
				response = ftpClient.changeWorkingDirectory(cbDir);
				if (!response) {
					ftpClient.disconnect();
					exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
							"Upload", "");
					;
					exceptionCode.setResponse(fileName);
					throw new RuntimeCustomException(exceptionCode);
				}
				fileName = fileName.toUpperCase();
				fileName = fileName.substring(0, fileName.lastIndexOf('.')) + "_"
						+ SessionContextHolder.getContext().getVisionId() + "." + getFileExtension() + "";
				InputStream in = new ByteArrayInputStream(data);
				ftpClient.storeFile(fileName, in);
				in.close(); // close the io streams
				ftpClient.disconnect();
			}
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload", "");
			;
			exceptionCode.setResponse(fileName);
			throw new RuntimeCustomException(exceptionCode);
		}
		exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Upload", "");
		exceptionCode.setOtherInfo(fileName);
		return exceptionCode;
	}

	public ExceptionCode doExecuteUnixScriptDBP(String command) {
		ExceptionCode exceptionCode = new ExceptionCode();
		try {
			setUploadDownloadDirFromDB();
			if (securedFtp) {
				JSch jsch = new JSch();
				jsch.setKnownHosts(getKnownHostsFileName());
				// hostName="10.16.1.101";
				Session session = jsch.getSession(getUserName(), getHostName());
				{ // "interactive" version // can selectively update specified
					// known_hosts file or execute commands in specific hosts
					// need to implement UserInfo interface
					// MyUserInfo is a swing implementation provided in
					// examples/Sftp.java in the JSch dist
					UserInfo ui = new MyUserInfo();
					session.setUserInfo(ui); // OR non-interactive version.
												// Relies in host key being in
												// known-hosts file
					session.setPassword(getPassword());
				}
				session.setConfig("StrictHostKeyChecking", "no");
				session.connect();
				Channel channel = session.openChannel("shell");
				OutputStream inputstream_for_the_channel = channel.getOutputStream();
				PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
				channel.connect();
				InputStream in = channel.getInputStream();
				/* commander.println("cd "+scriptDir); */
				StringBuilder cmd = new StringBuilder();
				cmd.append(command);
				commander.println(cmd);
				commander.println("exit");
				commander.close();
				byte[] tmp = new byte[1024];
				while (true) {
					while (in.available() > 0) {
						int i = in.read(tmp, 0, 1024);
						if (i < 0)
							break;
					}
					if (channel.isClosed()) {
						System.out.println("Err Code: " + channel.getExitStatus() + "Err Msg: "
								+ String.valueOf(channel.getExtInputStream()));
						exceptionCode.setErrorCode(channel.getExitStatus());
						exceptionCode.setErrorMsg(String.valueOf(channel.getExtInputStream()));
						break;
					}
					Thread.sleep(1000);
				}
				channel.disconnect();
				session.disconnect();
			}
		} catch (Exception e) {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.ERRONEOUS_OPERATION,
					"Unix Script Execution", e.getMessage());
			return exceptionCode;
		}
		if (exceptionCode.getErrorCode() == Constants.STATUS_ZERO) {
			exceptionCode.setErrorCode(Constants.SUCCESSFUL_OPERATION);
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION,
					"Unix Script Execution", "Post Activity Script Executed Successfully");
		} else {
			exceptionCode.setErrorCode(Constants.ERRONEOUS_OPERATION);
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.ERRONEOUS_OPERATION,
					"Unix Script Execution", "Error when executing Post Activity Script");
		}
		return exceptionCode;
	}

	public String getExcelUploadServerType() {
		return excelUploadServerType;
	}

	public void setExcelUploadServerType(String excelUploadServerType) {
		this.excelUploadServerType = excelUploadServerType;
	}

	public String getExcelDataPathInWindowsSever() {
		return excelDataPathInWindowsSever;
	}

	public void setExcelDataPathInWindowsSever(String excelDataPathInWindowsSever) {
		this.excelDataPathInWindowsSever = excelDataPathInWindowsSever;
	}

	public ExceptionCode listFilesFromFtpWindowServer(int dirType, String orderBy) {
		ExceptionCode exceptionCode = null;
		TelnetConnection telnetConnection = null;
		try {

			FTPClient ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				ftpClient.disconnect();
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Upload",
						"");
				;
				throw new RuntimeCustomException(exceptionCode);
			}
			if (dirType == DIR_TYPE_DOWNLOAD)
				// ftpClient.sendCommand("cd "+downloadDir);
				response = ftpClient.changeWorkingDirectory(downloadDir);
			else
				// ftpClient.sendCommand("cd "+buildLogsDir);
				response = ftpClient.changeWorkingDirectory(buildLogsDir);

			FTPFile[] files = ftpClient.listFiles();
			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			for (FTPFile fileName : files) {
				if (fileName.getName().endsWith(".zip") || fileName.getName().endsWith(".tar"))
					continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName.getName());
				fileInfoVb.setSize(formatFileSize(fileName.getSize()));
				/*
				 * if(dirType == 1){ //fileInfoVb.setDate(formatDate(fileName));
				 * lFileList.add(fileInfoVb); }
				 */
				if (dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "_") > 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if (dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") <= 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if ((dirType == 2 || dirType == 1)
						&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") > 0)) {
					fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}
			/*
			 * List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			 * telnetConnection = new
			 * TelnetConnection(hostName,userName,password, prompt);
			 * //telnetConnection.connect(getServerType());
			 * telnetConnection.connect(); if(dirType == DIR_TYPE_DOWNLOAD)
			 * telnetConnection.sendCommand("cd "+downloadDir); else
			 * telnetConnection.sendCommand("cd "+buildLogsDir); String
			 * responseStr = telnetConnection.sendCommand("dir "); String[]
			 * fileEntryArray = responseStr.split("\r\n"); FTPClientConfig conf
			 * = new FTPClientConfig(getServerType());
			 * conf.setServerTimeZoneId(getTimezoneId()); UnixFTPEntryParser
			 * unixFtpEntryParser = new UnixFTPEntryParser(conf); List<String>
			 * fileEntryList = unixFtpEntryParser.preParse(new
			 * LinkedList<String>(Arrays.asList(fileEntryArray))); List<FTPFile>
			 * lfiles = new ArrayList<FTPFile>(fileEntryList.size()); for(String
			 * fileEntry:fileEntryList){ FTPFile ftpFile =
			 * unixFtpEntryParser.parseFTPEntry(fileEntry); if(ftpFile != null)
			 * lfiles.add(ftpFile); } for(FTPFile fileName:lfiles){
			 * if(fileName.getName().endsWith(".zip") ||
			 * fileName.getName().endsWith(".tar")) continue; FileInfoVb
			 * fileInfoVb = new FileInfoVb();
			 * fileInfoVb.setName(fileName.getName());
			 * fileInfoVb.setSize(formatFileSize(fileName.getSize()));
			 * if(dirType == 1){ fileInfoVb.setDate(formatDate(fileName));
			 * lFileList.add(fileInfoVb); } if(dirType == 1 &&
			 * (fileInfoVb.getName().startsWith("VISION_UPLOAD") &&
			 * StringUtils.countOccurrencesOf(fileInfoVb.getName(),"_")>0)){
			 * Calendar cal = new GregorianCalendar(); int month =
			 * cal.get(Calendar.MONTH)+1; int year = cal.get(Calendar.YEAR); int
			 * day = cal.get(Calendar.DAY_OF_MONTH);
			 * fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day)
			 * , "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month),
			 * "0", 2)+"-"+year); lFileList.add(fileInfoVb); }else if(dirType ==
			 * 2 && (fileInfoVb.getName().startsWith("BUILDCRON") &&
			 * StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")<=0)){
			 * Calendar cal = new GregorianCalendar(); int month =
			 * cal.get(Calendar.MONTH)+1; int year = cal.get(Calendar.YEAR); int
			 * day = cal.get(Calendar.DAY_OF_MONTH);
			 * fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day)
			 * , "0", 2)+"-"+CommonUtils.getFixedLength(String.valueOf(month),
			 * "0", 2)+"-"+year); lFileList.add(fileInfoVb); }else if((dirType
			 * == 2 || dirType == 1)&&
			 * (StringUtils.countOccurrencesOf(fileInfoVb.getName(),"-")>0)){
			 * fileInfoVb.setDate(formatDate1(fileName));
			 * lFileList.add(fileInfoVb); } }
			 */
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
			// exceptionCode.setResponse(createParentChildRelations(createData(),orderBy,dirType));
			exceptionCode.setResponse(createParentChildRelations(lFileList, orderBy, dirType));
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} finally {
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
				telnetConnection = null;
			}
		}
		return exceptionCode;
	}

	public ExceptionCode listFilesFromSFtpServer(int dirType, String orderBy) {
		ExceptionCode exceptionCode = null;
		try {
			setUploadDownloadDirFromDB();
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			System.out.println("KnownHostsFileName :: : " + getKnownHostsFileName());
			System.out.println("UserName : " + getUserName() + " HostName : " + getHostName());
			Session session = jsch.getSession(getUserName(), getHostName());
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			System.out.println("Checking Connection ......................");
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			System.out.println("Connection Successfull!!");
			// System.out.println("PWD : "+sftpChannel.pwd());
			System.out.println("downloadDir : " + downloadDir + " buildLogsDir : " + buildLogsDir
					+ " DIR_TYPE_DOWNLOAD : " + DIR_TYPE_DOWNLOAD);
			if (dirType == DIR_TYPE_DOWNLOAD) {
				sftpChannel.cd(downloadDir);
			} else {
				sftpChannel.cd(buildLogsDir);
			}
			// System.out.println("After PWD : "+sftpChannel.pwd());
			// System.out.println("Changed Dir...");
			Vector<ChannelSftp.LsEntry> vtc = sftpChannel.ls("*.*");
			sftpChannel.disconnect();
			session.disconnect();
			List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
			// System.out.println("getServerType() : "+getServerType()+"
			// getTimezoneId() : "+getTimezoneId());
			FTPClientConfig conf1 = new FTPClientConfig(getServerType());
			conf1.setServerTimeZoneId(getTimezoneId());
			UnixFTPEntryParser unixFtpEntryParser = new UnixFTPEntryParser(conf1);

			// List<FTPFile> lfiles = new ArrayList<FTPFile>(vtc.size());
			List<String> lfiles = new ArrayList<String>(vtc.size());
			System.out.println(" vtc.size() : " + vtc.size());
			// System.out.println("----TEST---------------");
			for (ChannelSftp.LsEntry lsEntry : vtc) {
				// System.out.println("lsEntry.getFilename() :
				// "+lsEntry.getFilename());
				// FTPFile file=
				// unixFtpEntryParser.parseFTPEntry(lsEntry.getLongname());
				// System.out.println("file : "+file);
				// if(file != null)
				lfiles.add(lsEntry.getFilename());
			}
			// System.out.println("-------------------");
			System.out.println("Lfiles Size : " + lfiles.size());
			// for(FTPFile fileName:lfiles){
			for (String fileName : lfiles) {
				if (fileName.endsWith(".zip") || fileName.endsWith(".tar"))
					continue;
				FileInfoVb fileInfoVb = new FileInfoVb();
				fileInfoVb.setName(fileName);
				// fileInfoVb.setSize(formatFileSize(fileName.getSize()));
				/*
				 * if(dirType == 1){ fileInfoVb.setDate(formatDate(fileName));
				 * lFileList.add(fileInfoVb); }
				 */
				if (dirType == 1 && (fileInfoVb.getName().startsWith("VISION_UPLOAD")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "_") > 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if (dirType == 2 && (fileInfoVb.getName().startsWith("BUILDCRON")
						&& StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") <= 0)) {
					Calendar cal = new GregorianCalendar();
					int month = cal.get(Calendar.MONTH) + 1;
					int year = cal.get(Calendar.YEAR);
					int day = cal.get(Calendar.DAY_OF_MONTH);
					fileInfoVb.setDate(CommonUtils.getFixedLength(String.valueOf(day), "0", 2) + "-"
							+ CommonUtils.getFixedLength(String.valueOf(month), "0", 2) + "-" + year);
					lFileList.add(fileInfoVb);
				} else if ((dirType == 2 || dirType == 1)
						&& (StringUtils.countOccurrencesOf(fileInfoVb.getName(), "-") > 0)) {
					fileInfoVb.setDate(formatDate1(fileName));
					lFileList.add(fileInfoVb);
				}
			}
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
			exceptionCode.setResponse(createParentChildRelations(lFileList, orderBy, dirType));
		} catch (FileNotFoundException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (IOException e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			;
			throw new RuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	private String formatDate1(String fileName) {
		String fileName1 = fileName;
		String year = fileName1.substring(fileName1.length() - 14, fileName1.length() - 10);
		String month = fileName1.substring(fileName1.length() - 9, fileName1.length() - 7);
		String day = fileName1.substring(fileName1.length() - 6, fileName1.length() - 4);
		return CommonUtils.getFixedLength(day, "0", 2) + "-" + CommonUtils.getFixedLength(month, "0", 2) + "-" + year;
	}

	private void setUploadDownloadDirFromDB() {
		String uploadLogFilePathFromDB = getVisionVariableValue("JAVA_VISION_XLUPL_LOG_FILE_PATH");
		if (uploadLogFilePathFromDB != null && !uploadLogFilePathFromDB.isEmpty()) {
			String[] downloadPath = uploadLogFilePathFromDB.split("\\\\");
			int length = downloadPath.length;
			// downloadDir = downloadPath[length-1];
			downloadDir = uploadLogFilePathFromDB;
		}
		String uploadDataFilePathFromDB = getVisionVariableValue("JAVA_VISION_XLUPL_DATA_FILE_PATH");
		if (uploadDataFilePathFromDB != null && !uploadDataFilePathFromDB.isEmpty()) {
			String[] uploadPath = uploadDataFilePathFromDB.split("\\\\");
			int length = uploadPath.length;
			uploadDir = uploadPath[length - 1];
			uploadDir = uploadDataFilePathFromDB;
		}
		String buildLogsFilePathFromDB = getVisionVariableValue("JAVA_BUILDCRON_LOG_FILE_PATH");
		if (buildLogsFilePathFromDB != null && !buildLogsFilePathFromDB.isEmpty()) {
			String[] buildLogPath = buildLogsFilePathFromDB.split("\\\\");
			int length = buildLogPath.length;
			buildLogsDir = buildLogPath[length - 1];
			buildLogsDir = buildLogsFilePathFromDB;
		}
		String uploadFileChkIntervelFromDB = getVisionVariableValue("VISION_XLUPL_FILE_CHK_INTVL");
		if (uploadFileChkIntervelFromDB != null && !uploadFileChkIntervelFromDB.isEmpty()) {
			if (ValidationUtil.isValidId(uploadFileChkIntervelFromDB))
				uploadFileChkIntervel = Integer.valueOf(uploadFileChkIntervelFromDB);
		}
		String scriptPathFromDB = getVisionVariableValue("BUILDCRON_SCRIPTS_PATH");
		if (scriptPathFromDB != null && !scriptPathFromDB.isEmpty()) {
			String[] scriptPath = scriptPathFromDB.split("\\\\");
			int length = scriptPath.length;
			scriptDir = scriptPath[length - 1];
			scriptDir = "/" + scriptPathFromDB;
		}
		String excelDataPathInWindowsSeverDB = getVisionVariableValue("EXCEL_DATA_PATH_IN_WINDOWS_SEVER");
		if (excelDataPathInWindowsSeverDB != null && !excelDataPathInWindowsSeverDB.isEmpty()) {
			excelDataPathInWindowsSever = excelDataPathInWindowsSeverDB;
		}
	}

	private BufferedInputStream downloadFilesFromFTPWindows(String pFileNames, int dirType) {
		BufferedInputStream bufferedInputStream = null;
		TelnetConnection telnetConnection = null;
		String[] fileNames = pFileNames.split(" @- ");
		pFileNames = pFileNames.replaceAll(" @- ", " ");
		setUploadDownloadDirFromDB();
		FTPClient ftpClient = null;
		boolean response;
		try {
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				ftpClient.disconnect();
				throw new FTPConnectionClosedException("Unable to connect to Remote Computer");
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			if (dirType == DIR_TYPE_DOWNLOAD)
				response = ftpClient.changeWorkingDirectory(downloadDir);
			else
				response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				ftpClient.disconnect();
				throw new FTPConnectionClosedException("Unable to connect to Remote Computer");
			}
			if (fileNames.length == 1) {
				bufferedInputStream = new BufferedInputStream(ftpClient.retrieveFileStream(fileNames[0]));
			} else if (fileNames.length > 1) {

				/*
				 * String lFileList =""; for(String lFileInfoVb : fileNames){
				 * //lFileList += "\\"+lFileInfoVb +" "; lFileList +=
				 * "\"E:\\Vision_FTP\\XLUPLOADLOGS\\"+lFileInfoVb +"\" "; }
				 * ftpClient.sendCommand("del logs.zip\"");
				 * ftpClient.sendCommand("zip logs.zip\" "+lFileList);
				 */
				telnetConnection = new TelnetConnection(hostName, userName, password, prompt);
				telnetConnection.connect();
				// telnetConnection.sendCommand("e:");
				if (dirType == DIR_TYPE_DOWNLOAD)
					telnetConnection.sendCommand("cd " + processDir + downloadDir);
				else
					telnetConnection.sendCommand("cd " + processDir + buildLogsDir);
				telnetConnection.sendCommand(foderDrive);
				telnetConnection.sendCommand("del logs.tar ");
				telnetConnection.sendCommand("zip logs.tar " + pFileNames);
				ftpClient = getConnection();
				ftpClient.connect(getHostName());
				response = ftpClient.login(getUserName(), getPassword());
				if (!response) {
					ftpClient.disconnect();
					throw new FTPConnectionClosedException("Unable to connect to Remote Computer");
				}
				ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
				if (dirType == DIR_TYPE_DOWNLOAD)
					response = ftpClient.changeWorkingDirectory(downloadDir);
				else
					response = ftpClient.changeWorkingDirectory(buildLogsDir);
				if (!response) {
					ftpClient.disconnect();
					throw new FTPConnectionClosedException();
				}
				bufferedInputStream = new BufferedInputStream(ftpClient.retrieveFileStream("logs.tar"));
			} else {
				throw new FileNotFoundException("File not found on the Server.");
			}
		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			if (ftpClient != null && ftpClient.isConnected()) {
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
				ftpClient = null;
			}
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
			}
		}
		return bufferedInputStream;
	}

	public ExceptionCode fileDownload(int dirType, String fileNames, String strBuildNumber, String strBuild) {
		ExceptionCode exceptionCode = null;
		try {
			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + "\\";
			}
			System.out.print("File Path:" + filePath);
			if (dirType == 3) {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String extension = "";
				FileInfoVb fileInfoVb = new FileInfoVb();
				BuildSchedulesVb buildSchedulesVb = getBuildSchedulesDao().getQueryResultsForDetails(strBuildNumber,
						strBuild);
				String startTime = buildSchedulesVb.getStartTime();
				String status = buildSchedulesVb.getBuildScheduleStatus();
				if (startTime != null && !startTime.isEmpty()
						&& ("E".equalsIgnoreCase(status) || "I".equalsIgnoreCase(status))) {
					if (startTime.indexOf(" ") > 0) {
						startTime = startTime.substring(0, startTime.indexOf(" "));
					}
					startTime = startTime.substring(6) + "-" + startTime.substring(3, 5) + "-"
							+ startTime.substring(0, 2);
					if ("ZZ".equalsIgnoreCase(buildSchedulesVb.getCountry())
							&& buildSchedulesDao.checkExpandFlagFor(buildSchedulesVb) > 0) {
						StringBuffer fileName = new StringBuffer();
						fileName.append(buildSchedulesVb.getBuild()).append("_").append(buildSchedulesVb.getCountry())
								.append("_").append(buildSchedulesVb.getLeBook()).append("_").append(startTime)
								.append(".zip");
						StringBuffer command = new StringBuffer();
						command.append(buildSchedulesVb.getBuild()).append("_").append("*").append("_")
								.append(startTime).append(".log");
						fileInfoVb = new FileInfoVb();
						fileInfoVb.setName(fileName.toString());
						in = getLogFiles(fileInfoVb, command.toString());
						file = new File(filePath + fileInfoVb.getName());
						fos = new FileOutputStream(file);
					} else {
						StringBuffer fileName = new StringBuffer();
						fileName.append(buildSchedulesVb.getBuild()).append("_").append(buildSchedulesVb.getCountry())
								.append("_").append(buildSchedulesVb.getLeBook()).append("_").append(startTime)
								.append(".log");
						extension = ".txt";
						fileInfoVb.setName(fileName.toString());
						in = getLogFile(fileInfoVb);
						file = new File(filePath + fileInfoVb.getName() + extension);
						fos = new FileOutputStream(file);
					}
					int bit = 4096;
					while ((bit) >= 0) {
						bit = in.read();
						fos.write(bit);
					}
					fos.close();
					exceptionCode = CommonUtils.getResultObject("", 1, "", "");
					exceptionCode.setResponse(1);
					exceptionCode.setRequest(fileInfoVb.getName() + extension);
					in.close();
				} else {
					exceptionCode = CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "", "");
					exceptionCode.setResponse(1);
				}
			} else {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String fName = "";
				int number = 0;
				// fileNames = fileNames.substring(0,fileNames.length()-4);
				String[] arrFileNames = fileNames.split(" @- ");
				if (arrFileNames.length == 1) {
					fName = arrFileNames[0] + ".txt";
					file = new File(filePath + fName);
					fos = new FileOutputStream(file);
					if ("WINDOWS".equalsIgnoreCase(getServerType())) {
						in = downloadFilesFromFTPWindows(fileNames, dirType);
					} else if (isSecuredFtp())
						in = downloadFilesFromSFTP(fileNames, dirType);
					else
						in = downloadFilesFromFTP(fileNames, dirType);
					number = 1;
				} else if (arrFileNames.length != 1) {
					if ("WINDOWS".equalsIgnoreCase(getServerType())) {
						in = downloadFilesFromFTPWindows(fileNames, dirType);
					} else if (isSecuredFtp())
						in = downloadFilesFromSFTP(fileNames, dirType);
					else
						in = downloadFilesFromFTP(fileNames, dirType);
					file = new File(filePath + "logs.tar");
					fos = new FileOutputStream(file);
					fName = "logs.tar";
					number = 2;
				} else {
					throw new FileNotFoundException("File not found on the Server.");
				}
				int bit = 4096;
				while ((bit) >= 0) {
					bit = in.read();
					fos.write(bit);
				}
				in.close();
				fos.close();
				exceptionCode = CommonUtils.getResultObject("", 1, "", "");
				exceptionCode.setRequest(fName);
				exceptionCode.setResponse(number);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return exceptionCode;
	}

	public String getProcessDir() {
		return processDir;
	}

	public void setProcessDir(String processDir) {
		this.processDir = processDir;
	}

	public String getFoderDrive() {
		return foderDrive;
	}

	public void setFoderDrive(String foderDrive) {
		this.foderDrive = foderDrive;
	}

	public ExceptionCode fileDownloadForAdf(int dirType, String fileNames, String strAdfNumber, String strAdfNode) {
		ExceptionCode exceptionCode = null;
		try {
			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + File.separator;
			}
			System.out.print("File Path:" + filePath + " dirType : " + dirType);
			if (dirType == 3) {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String extension = "";
				FileInfoVb fileInfoVb = new FileInfoVb();
				AdfSchedulesVb adfSchedulesVb = getAdfSchedulesDao().getQueryResultsForDetails(strAdfNumber);
				// String startTime = adfSchedulesVb.getStartTime();
				// String startTime = adfSchedulesVb.getLogStartTime();
				String startTime = ValidationUtil.isValid(adfSchedulesVb) ? adfSchedulesVb.getLogStartTime() : "";
				String status = ValidationUtil.isValid(adfSchedulesVb) ? adfSchedulesVb.getAdfScheduleStatus() : "";
				if (startTime != null && !startTime.isEmpty()
						&& ("E".equalsIgnoreCase(status) || "I".equalsIgnoreCase(status))) {
					if (startTime.indexOf(" ") > 0) {
						startTime = startTime.substring(0, startTime.indexOf(" "));
					}
					startTime = startTime.substring(6) + "-" + startTime.substring(3, 5) + "-"
							+ startTime.substring(0, 2);
					if ("ZZ".equalsIgnoreCase(adfSchedulesVb.getCountry())) {
						StringBuffer fileName = new StringBuffer();
						fileName.append(adfSchedulesVb.getBuild()).append("_").append(adfSchedulesVb.getCountry())
								.append("_").append(adfSchedulesVb.getLeBook()).append("_").append(startTime)
								.append(".zip");
						StringBuffer command = new StringBuffer();
						command.append(adfSchedulesVb.getBuild()).append("_").append("*").append("_").append(startTime)
								.append(".log");
						fileInfoVb = new FileInfoVb();
						fileInfoVb.setName(fileName.toString());
						String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
						if (!ValidationUtil.isValid(environmentParam))
							environmentParam = "PRODUCTION";
						// To get host name/IP Address of the server from which
						// the Logs will be displayed.
						String hostNameBuild = getVisionUploadDao().getServerCredentials(environmentParam, strAdfNode,
								"NODE_IP");
						in = getLogFilesForBuilds(fileInfoVb, command.toString(), hostNameBuild);
						file = new File(filePath + fileInfoVb.getName());
						fos = new FileOutputStream(file);
					} else {
						StringBuffer fileName = new StringBuffer();
						String leBookName = adfSchedulesVb.getLeBook();
						if (ValidationUtil.isValid(leBookName) && leBookName.contains("-")
								&& leBookName.indexOf("-") != leBookName.lastIndexOf("-")) {
							leBookName = leBookName.substring(leBookName.indexOf("-") + 2, leBookName.length());
							leBookName = getAdfSchedulesDao().removeDescLeBook(leBookName);
						}
						fileName.append("ADF").append("_").append(adfSchedulesVb.getMajorBuild()).append("_")
								.append(adfSchedulesVb.getCountry()).append(leBookName).append("_").append(startTime)
								.append(".log");
						extension = ".txt";
						fileInfoVb.setName(fileName.toString());
						System.out.println("File Name ::::: " + fileInfoVb.getName());
						/* in = getLogFile(fileInfoVb); */
						in = getLogFileForAdf(fileInfoVb, strAdfNode);
						file = new File(filePath + fileInfoVb.getName() + extension);
						fos = new FileOutputStream(file);
					}
					int bit = 4096;
					while ((bit) >= 0) {
						bit = in.read();
						fos.write(bit);
					}
					fos.close();
					exceptionCode = CommonUtils.getResultObject("", 1, "", "");
					exceptionCode.setResponse(1);
					exceptionCode.setRequest(fileInfoVb.getName() + extension);
					in.close();
				} else {
					exceptionCode = CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "", "");
					exceptionCode.setResponse(1);
				}
			} else {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String fName = "";
				int number = 0;
				// fileNames = fileNames.substring(0,fileNames.length()-4);
				String[] arrFileNames = fileNames.split(" @- ");
				if (arrFileNames.length == 1) {
					fName = arrFileNames[0] + ".txt";
					file = new File(filePath + fName);
					fos = new FileOutputStream(file);
					if (isSecuredFtp())
						in = downloadFilesFromSFTP(fileNames, dirType);
					else
						in = downloadFilesFromFTP(fileNames, dirType);
					number = 1;
				} else if (arrFileNames.length != 1) {
					if (isSecuredFtp())
						in = downloadFilesFromSFTP(fileNames, dirType);
					else
						in = downloadFilesFromFTP(fileNames, dirType);
					file = new File(filePath + "logs.tar");
					fos = new FileOutputStream(file);
					fName = "logs.tar";
					number = 2;
				} else {
					throw new FileNotFoundException("File not found on the Server.");
				}
				int bit = 4096;
				while ((bit) >= 0) {
					bit = in.read();
					fos.write(bit);
				}
				in.close();
				fos.close();
				exceptionCode = CommonUtils.getResultObject("", 1, "", "");
				exceptionCode.setRequest(fName);
				exceptionCode.setResponse(number);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return exceptionCode;
	}

	public BufferedInputStream getLogFileForAdf(FileInfoVb fileInfoVb, String CurrNode) {
		FTPClient ftpClient = null;
		BufferedInputStream input = null;
		try {
			setUploadDownloadDirFromDB();
			if (isSecuredFtp()) {
				// return getLogFileFromSFTPForAdf(fileInfoVb,CurrNode);
				System.out.println("ADF Error File : " + fileInfoVb.getFile());
				return getLogFileFromSFTP(fileInfoVb);
			}
			ftpClient = getConnection();
			ftpClient.connect(getHostName());
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			input = new BufferedInputStream(ftpClient.retrieveFileStream(fileInfoVb.getName()));
			if (input == null) {
				input = new BufferedInputStream(ftpClient.retrieveFileStream("BUILDCRON.log"));
				fileInfoVb.setName("BUILDCRON.log");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (ftpClient != null)
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
		}
		return input;
	}

	public BufferedInputStream getLogFileFromSFTPForAdf(FileInfoVb fileInfoVb, String CurrNode) {
		BufferedInputStream input = null;
		Session session = null;
		try {
			setUploadDownloadDirFromDB();
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			String environmentParam = System.getenv("VISION_SERVER_ENVIRONMENT");
			if (!ValidationUtil.isValid(environmentParam))
				environmentParam = "PRODUCTION";
			String accurateHostName = getVisionUploadDao().getServerCredentials(environmentParam, CurrNode, "NODE_IP");
			session = jsch.getSession(getUserName(), accurateHostName);
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(buildLogsDir);
			try {
				InputStream ins = sftpChannel.get(fileInfoVb.getName());
				input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
			} catch (SftpException ex) {
				try {
					if (input == null) {
						InputStream ins = sftpChannel.get("BUILDCRON.log");
						input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
						fileInfoVb.setName("BUILDCRON.log");
					}
				} catch (SftpException ex1) {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (session != null)
				session.disconnect();
		}
		return input;
	}

	public BufferedInputStream getLogFilesForBuilds(FileInfoVb fileInfoVb, String command, String hostNameBuild) {
		FTPClient ftpClient = null;
		TelnetConnection telnetConnection = null;
		BufferedInputStream input = null;
		try {
			setUploadDownloadDirFromDB();
			if (isSecuredFtp()) {
				return getLogFilesFromSFTPForBuild(fileInfoVb, command, hostNameBuild);
			}
			telnetConnection = new TelnetConnection(hostNameBuild, userName, password, prompt);
			telnetConnection.connect();
			telnetConnection.sendCommand("cd " + buildLogsDir);
			telnetConnection.sendCommand("tar -cvf " + fileInfoVb.getName() + " " + command);
			ftpClient = getConnection();
			ftpClient.connect(hostNameBuild);
			boolean response = ftpClient.login(getUserName(), getPassword());
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			response = ftpClient.changeWorkingDirectory(buildLogsDir);
			if (!response) {
				logger.error("Unable to login to the FTP Server.");
				return null;
			}
			ftpClient.setFileType(FTPClient.BINARY_FILE_TYPE);
			input = new BufferedInputStream(ftpClient.retrieveFileStream(fileInfoVb.getName()));
			if (input == null) {
				input = new BufferedInputStream(ftpClient.retrieveFileStream("BUILDCRON.log"));
				fileInfoVb.setName("BUILDCRON.log");
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (ftpClient != null)
				try {
					ftpClient.disconnect();
				} catch (IOException e) {
					e.printStackTrace();
				}
			if (telnetConnection != null && telnetConnection.isConnected()) {
				telnetConnection.disconnect();
			}
		}
		return input;
	}

	public BufferedInputStream getLogFilesFromSFTPForBuild(FileInfoVb fileInfoVb, String command,
			String hostNameBuild) {
		BufferedInputStream input = null;
		Session session = null;
		Channel shellChannel = null;
		try {
			setUploadDownloadDirFromDB();
			JSch jsch = new JSch();
			jsch.setKnownHosts(getKnownHostsFileName());
			session = jsch.getSession(getUserName(), hostNameBuild);
			{ // "interactive" version // can selectively update specified
				// known_hosts file
				// need to implement UserInfo interface
				// MyUserInfo is a swing implementation provided in
				// examples/Sftp.java in the JSch dist
				UserInfo ui = new MyUserInfo();
				session.setUserInfo(ui); // OR non-interactive version. Relies
											// in host key being in known-hosts
											// file
				session.setPassword(getPassword());
			}
			session.setConfig("StrictHostKeyChecking", "no");
			session.connect();

			shellChannel = session.openChannel("shell");
			OutputStream inputstream_for_the_channel = shellChannel.getOutputStream();
			PrintStream commander = new PrintStream(inputstream_for_the_channel, true);
			shellChannel.connect();
			commander.println("cd " + buildLogsDir);
			commander.println("tar -cvf " + fileInfoVb.getName() + " " + command);
			commander.println("exit");
			commander.close();
			do {
				Thread.sleep(1000);
			} while (!shellChannel.isEOF());
			Channel channel = session.openChannel("sftp");
			channel.connect();
			ChannelSftp sftpChannel = (ChannelSftp) channel;
			sftpChannel.cd(buildLogsDir);
			try {
				InputStream ins = sftpChannel.get(fileInfoVb.getName());
				input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
			} catch (SftpException exp) {
				try {
					InputStream ins = sftpChannel.get("BUILDCRON.log");
					input = new BufferedInputStream(new ByteArrayInputStream(IOUtils.toByteArray(ins)));
					fileInfoVb.setName("BUILDCRON.log");
				} catch (SftpException ex) {

				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			logger.error("Unable to login to the FTP Server.");
			return null;
		} finally {
			if (session != null)
				session.disconnect();
		}
		return input;
	}

	public AdfSchedulesDao getAdfSchedulesDao() {
		return adfSchedulesDao;
	}

	public void setAdfSchedulesDao(AdfSchedulesDao adfSchedulesDao) {
		this.adfSchedulesDao = adfSchedulesDao;
	}

	
	public ExceptionCode listTableUploadLogs(int dirType, String orderBy) {
		ExceptionCode exceptionCode = new ExceptionCode();
		List<FileInfoVb> lFileList = new ArrayList<FileInfoVb>();
		File directoryPath = null;
		try {
			setUploadDownloadDirFromDB();
			System.out.println("dirType : " + dirType);
			if (dirType == DIR_TYPE_DOWNLOAD) {
				System.out.println("downloadDir " + downloadDir);
				directoryPath = new File("" + downloadDir);
			} else if (dirType == 4) {
				System.out.println("feedLogsDir " + feedLogsDir);
				directoryPath = new File("" + feedLogsDir);
			} else {
				System.out.println("buildLogsDir " + buildLogsDir);
				directoryPath = new File("" + buildLogsDir);
			}
			File contents[] = directoryPath.listFiles();

			if (contents != null && contents.length > 0) {
				System.out.println(contents.length);
				for (File fileName : contents) {
					FileInfoVb fileInfoVb = new FileInfoVb();
					fileInfoVb.setName(fileName.getName());
					fileInfoVb.setSize(formatFileSize(fileName.length()));
					System.out.println("BEFORE Format : " + fileName.lastModified());
					SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
					System.out.println("After Format : " + sdf.format(fileName.lastModified()));
					fileInfoVb.setDate(sdf.format(fileName.lastModified()));
					lFileList.add(fileInfoVb);

					/*
					 * if ((fileInfoVb.getName().startsWith("VISION_UPLOAD") &&
					 * StringUtils.countOccurrencesOf(fileInfoVb.getName(), "_")
					 * > 0)) { Calendar cal = new GregorianCalendar(); int month
					 * = cal.get(Calendar.MONTH) + 1; int year =
					 * cal.get(Calendar.YEAR); int day =
					 * cal.get(Calendar.DAY_OF_MONTH);
					 * fileInfoVb.setDate(CommonUtils.getFixedLength(String.
					 * valueOf(day), "0", 2) + "-" +
					 * CommonUtils.getFixedLength(String.valueOf(month), "0", 2)
					 * + "-" + year); lFileList.add(fileInfoVb); } else if
					 * (StringUtils.countOccurrencesOf(fileInfoVb.getName(),
					 * "-") > 0) { lFileList.add(fileInfoVb);
					 * 
					 * }
					 */

				}
			} else {
				exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR,
						"Download", "");
				// throw new RuntimeCustomException(exceptionCode);
			}

			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.SUCCESSFUL_OPERATION, "Download", "");
			exceptionCode.setResponse(createParentChildRelations(lFileList, orderBy, dirType));
		} catch (FileNotFoundException e) {
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");
			// throw new RuntimeCustomException(exceptionCode);
		} catch (Exception e) {
			e.printStackTrace();
			exceptionCode = CommonUtils.getResultObject(SERVICE_NAME, Constants.FILE_UPLOAD_REMOTE_ERROR, "Download",
					"");

			// throw new RuntimeCustomException(exceptionCode);
		}
		return exceptionCode;
	}

	public ExceptionCode fileDownloadNew(int dirType, String fileNames, String strBuildNumber, String strBuild,
			String buildModule, String parentModule, String threadFlag, String node) {
		System.out.println(dirType);
		ExceptionCode exceptionCode = null;
		VisionUsersVb visionUsersVb = SessionContextHolder.getContext();
		String sessionId = "SC" + visionUsersVb.getVisionId();
		try {
			System.out.println("Fetch Temporary Path");
			logger.error("Fetch Temporary Path");
			String filePath = System.getProperty("java.io.tmpdir");
			if (!ValidationUtil.isValid(filePath)) {
				filePath = System.getenv("TMP");
			}
			if (ValidationUtil.isValid(filePath)) {
				filePath = filePath + File.separator;
			}
			System.out.print("File Path:" + filePath);
			if (dirType == 3) {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String extension = "";
				FileInfoVb fileInfoVb = new FileInfoVb();
				BuildSchedulesVb buildSchedulesVb = getBuildSchedulesDao().getQueryResultsForDetails(strBuildNumber,
						strBuild);
				String startTime = buildSchedulesVb.getStartTime();
				String status = buildSchedulesVb.getBuildScheduleStatus();
				if (startTime != null && !startTime.isEmpty()
						&& ("E".equalsIgnoreCase(status) || "I".equalsIgnoreCase(status))) {
					if (startTime.indexOf(" ") > 0) {
						startTime = startTime.substring(0, startTime.indexOf(" "));
					}
					startTime = startTime.substring(6) + "-" + startTime.substring(3, 5) + "-"
							+ startTime.substring(0, 2);
					if ("ZZ".equalsIgnoreCase(buildSchedulesVb.getCountry())
							&& buildSchedulesDao.checkExpandFlagFor(buildSchedulesVb) > 1) {
						StringBuffer fileName = new StringBuffer();
						fileName.append(buildSchedulesVb.getBuild()).append("_").append(buildSchedulesVb.getCountry())
								.append("_").append(buildSchedulesVb.getLeBook()).append("_").append(startTime)
								.append(".zip");
						StringBuffer command = new StringBuffer();
						command.append(buildSchedulesVb.getBuild()).append("_").append("*").append("_")
								.append(startTime).append(".log");
						fileInfoVb = new FileInfoVb();
						fileInfoVb.setName(fileName.toString());
						in = getLogFiles(fileInfoVb, command.toString());
						file = new File(filePath + fileInfoVb.getName());
						fos = new FileOutputStream(file);
					} else {
						StringBuffer fileName = new StringBuffer();
						fileName.append(buildSchedulesVb.getBuild())
								.append("_").append(buildSchedulesVb.getCountry()).append("_")
								.append(buildSchedulesVb.getLeBook()).append("_").append(startTime).append(".log");
						extension = ".txt";
						fileInfoVb.setName(fileName.toString());

						// in =
						// getLogFile(fileInfoVb,buildModule,parentModule,threadFlag,node);
						if (ValidationUtil.isValid(buildModule)) {
							String fileNameModule = fileInfoVb.getName().replaceAll(".log", "");
							if (!ValidationUtil.isValid(threadFlag)) {
								threadFlag = "false";
							}
							if ("false".equalsIgnoreCase(threadFlag)) {
								fileNameModule = fileNameModule + "_" + buildModule + "_" + sessionId + ".log";
							} else {
								fileNameModule = fileNameModule + "_" + parentModule + "_" + buildModule + "_"
										+ sessionId + ".log";
							}
							file = new File(filePath + fileNameModule + extension);
						} else {
							file = new File(filePath + fileInfoVb.getName() + extension);
						}
						fos = new FileOutputStream(file);
					}
					int bit = 4096;
					while ((bit) >= 0) {
						bit = in.read();
						fos.write(bit);
					}
					fos.close();

					exceptionCode = CommonUtils.getResultObject("", 1, "", "");
					exceptionCode.setResponse(1);
					exceptionCode.setRequest(fileInfoVb.getName() + extension);
					in.close();
				} else {
					exceptionCode = CommonUtils.getResultObject("", Constants.ERRONEOUS_OPERATION, "", "");
					exceptionCode.setResponse(1);
				}
			} else {
				BufferedInputStream in = null;
				File file = null;
				FileOutputStream fos = null;
				String fName = "";
				int number = 0;
				// fileNames = fileNames.substring(0,fileNames.length()-4);
				String[] arrFileNames = fileNames.split(" @- ");
				if (arrFileNames != null && arrFileNames.length > 0) {
					downloadFilesInWindows(arrFileNames, dirType);
					if (arrFileNames.length != 1)
						number = 2;
					else
						number = 1;
				} else {
					throw new FileNotFoundException("File not found on the Server.");
				}
				/*
				 * if(arrFileNames.length == 1){ fName = arrFileNames[0]+".txt";
				 * file = new File(filePath+fName); fos = new
				 * FileOutputStream(file);
				 * downloadFilesInWindows(arrFileNames,dirType);
				 * if(isSecuredFtp()) in = downloadFilesFromSFTP(fileNames,
				 * dirType); else in = downloadFilesFromFTP(fileNames, dirType);
				 * number = 1; }else if(arrFileNames.length != 1){
				 * if(isSecuredFtp()) in = downloadFilesFromSFTP(fileNames,
				 * dirType); else in = downloadFilesFromFTP(fileNames, dirType);
				 * file = new File(filePath+"logs.tar"); fos = new
				 * FileOutputStream(file); fName = "logs.tar"; number = 2;
				 * }else{ throw new FileNotFoundException(
				 * "File not found on the Server."); } int bit = 4096;
				 * while((bit) >= 0){ bit = in.read(); fos.write(bit); }
				 * in.close(); fos.close();
				 */
				exceptionCode = CommonUtils.getResultObject("", 1, "", "");
				exceptionCode.setRequest(fName);
				exceptionCode.setResponse(number);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return exceptionCode;
	}
	
	public void downloadFilesInWindows(String[] logFile, int dirType) {
		ByteArrayOutputStream out = null;
		OutputStream outputStream = null;
		try {
			String tmpFilePath = System.getProperty("java.io.tmpdir");
			String filePath = "";
			System.out.println("dirType " + dirType);
			logger.info("dirType " + dirType);
			if (dirType == DIR_TYPE_DOWNLOAD)
				filePath = downloadDir;
			else
				filePath = "";

			System.out.println("downloadDir " + downloadDir);
			logger.info("downloadDir " + downloadDir);
			if (logFile.length > 1) {
				FileOutputStream fos = new FileOutputStream(tmpFilePath + File.separator + "logs.zip");
				ZipOutputStream zipOut = new ZipOutputStream(new BufferedOutputStream(fos));
				for (int i = 0; i < logFile.length; i++) {
					FileInputStream fis = new FileInputStream(filePath + File.separator + logFile[i]);
					ZipEntry ze = new ZipEntry(logFile[i]);
					zipOut.putNextEntry(ze);
					byte[] tmp = new byte[4 * 1024];
					int size = 0;
					while ((size = fis.read(tmp)) != -1) {
						zipOut.write(tmp, 0, size);
					}
					fis.close();
				}
				zipOut.close();
				fos.close();
			} else {
				/*
				 * File lfile = new File(tmpFilePath + File.separator +
				 * "logs.zip"); if (lfile.exists()) { lfile.delete(); }
				 */
				File my_file = new File(filePath + File.separator + logFile[0]);
				out = new ByteArrayOutputStream();
				FileInputStream in = new FileInputStream(my_file);
				out = new ByteArrayOutputStream();
				my_file = new File(tmpFilePath + File.separator + logFile[0]);
				if (my_file.exists()) {
					my_file.delete();
				}
				my_file.createNewFile();
				outputStream = new FileOutputStream(tmpFilePath + File.separator + logFile[0]);
				int length = logFile[0].length();
				int bufferSize = 1024;
				byte[] buffer = new byte[bufferSize];
				while ((length = in.read(buffer)) != -1) {
					out.write(buffer, 0, length);
				}
				out.writeTo(outputStream);
				outputStream.flush();
				outputStream.close();
				out.flush();
				out.close();
				in.close();

			}
		} catch (Exception e) {
			e.printStackTrace();

		}
		// return bufferedInputStream;
	}
	
}
