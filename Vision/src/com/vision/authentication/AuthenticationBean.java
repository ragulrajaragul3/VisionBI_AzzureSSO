/**
 * 
 */
package com.vision.authentication;

import java.io.File;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.springframework.web.context.ServletContextAware;

import com.vision.dao.CommonDao;
import com.vision.dao.VisionUsersDao;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.ValidationUtil;
import com.vision.vb.MenuVb;
import com.vision.vb.ProfileData;
import com.vision.vb.VisionUsersVb;

/**
 * @author Bala Satya Praksh.B
 *
 */
public class AuthenticationBean implements ServletContextAware{

	public static Logger logger = Logger.getLogger(AuthenticationBean.class);
	private VisionUsersDao visionUsersDao;
	private CommonDao commonDao;
	private ServletContext servletContext;

	public boolean processLogin(HttpServletRequest request, HttpServletResponse response){
		HttpSession httpses = request.getSession();
		if(httpses == null || httpses.getAttribute("ntLoginDetails") == null){
			request.setAttribute("status", "LoginError");
			logger.error("Invalid user Login Id");
			return false;
		}
		String userId = (String)httpses.getAttribute("ntLoginDetails");
		try{
				if(ValidationUtil.isValid(userId) && (httpses.getAttribute("userDetails") == null || ((VisionUsersVb)httpses.getAttribute("userDetails")).getVisionId() == 0)){
					String strUserName = userId.indexOf("\\") >=0 ? userId.substring(userId.indexOf("\\"), userId.length()-1) : userId;
					VisionUsersVb visionUsersVb = new VisionUsersVb();
					visionUsersVb.setUserLoginId(strUserName.toUpperCase());
					visionUsersVb.setRecordIndicator(0);
					visionUsersVb.setUserStatus(0);
					List<VisionUsersVb> lUsers = visionUsersDao.getActiveUserByUserLoginIdorEmail(visionUsersVb);
					if(lUsers == null || lUsers.isEmpty() || lUsers.size() > 1){
						request.setAttribute("status", "LoginError");
						logger.error("User does not exists or more than one user exists with same login id["+strUserName+"]");
						return false;
					}
					VisionUsersVb lUser = ((ArrayList<VisionUsersVb> )lUsers).get(0);
					lUser.setLastSuccessfulLoginDate(lUser.getLastActivityDate());
					visionUsersDao.updateActivityDateByUserLoginId(lUser);
					
					ArrayList<Object> result = getMenuForUser(lUser);
					httpses.setAttribute("userDetails", lUser);
					httpses.setAttribute("menuDetails", result);
					
					String country = lUser.getCountry();
					String leBook = lUser.getLeBook();
					if("Y".equalsIgnoreCase(lUser.getUpdateRestriction()) && ValidationUtil.isValid(lUser.getCountry()) 
								&& ValidationUtil.isValid(lUser.getLeBook())){
						httpses.setAttribute("DEFAULT_CTRY_LEBOOK", country+"-"+leBook);
					    httpses.setAttribute("DEFAULT_LEGAL_VECHICLE", lUser.getLegalVehicle());
					    String legalVehicleDesc = visionUsersDao.getLegalVehicleStfDesc(lUser.getLegalVehicle());
					    httpses.setAttribute("DEFAULT_LEB_DESCRIPTION", legalVehicleDesc);
					}else{
						String countryLeBook = getVisionUsersDao().getDefaultCountryLeBook();
						leBook = countryLeBook.split("-")[1];
						if(!ValidationUtil.isValid(lUser.getCountry())){
							country= countryLeBook.split("-")[0];
						}
						String legalVehicle = getVisionUsersDao().getDefaultLegalVehicle(country, leBook);
						httpses.setAttribute("DEFAULT_CTRY_LEBOOK", countryLeBook);
						httpses.setAttribute("DEFAULT_LEGAL_VECHICLE", legalVehicle);
						String legalVehicleDesc = visionUsersDao.getLegalVehicleStfDesc(legalVehicle);
					    httpses.setAttribute("DEFAULT_LEB_DESCRIPTION", legalVehicleDesc);
					}
					 String OUC="zzzz";
				    if(lUser != null && "Y".equalsIgnoreCase(lUser.getUpdateRestriction())){
						OUC = lUser.getOucAttribute();
					}
				    httpses.setAttribute("DEFAULT_OUC", OUC);
					httpses.setAttribute("currPeriod", getVisionUsersDao().getCurrentPeriod());
					httpses.setAttribute("currYearMonth", getVisionUsersDao().getCurrentYearMonth());
					httpses.setAttribute("visionBusinessDay", getVisionUsersDao().getVisionBusinessDay(country, leBook));
				}else if(httpses.getAttribute("userDetails") != null && ((VisionUsersVb)httpses.getAttribute("userDetails")).getVisionId() != 0){
					VisionUsersVb lUserDetails = getUserDetails();
					visionUsersDao.updateActivityDateByUserLoginId(lUserDetails);
					httpses.setAttribute("userDetails", lUserDetails);
				}else{
					logger.error("Unusual case for login context");
					return false;
				}
			}
			catch(Exception e){
				logger.error("Exception in AuthenticationBean : " +  e.getMessage(),e);
				request.setAttribute("status", "LoginError");
				return false;
			}
			return true;
	}

	/**
	 * Returns the Profiles and Menu Items for the logged in user.
	 * @return ArrayList<Object>. Index 0 contains list of profiles of the top level menus and index 1 contains list of MenuVb.
	 */
	public ArrayList<Object> getMenuForUser(VisionUsersVb lCurrentUser){
		if(lCurrentUser == null){
			throw new RuntimeCustomException("Invalida session. Please reload the application.");
		}
		ArrayList<MenuVb> resultMenu = new ArrayList<MenuVb>();
		ArrayList<Object> result = new ArrayList<Object>();
		try{
			List<ProfileData> profileDataList = commonDao.getTopLevelMenu(lCurrentUser.getVisionId());
			if(profileDataList != null && !profileDataList.isEmpty()){
				for(ProfileData profileData:profileDataList){
					MenuVb lMenuVb = new MenuVb();
					lMenuVb.setMenuName(profileData.getMenuItem());
					lMenuVb.setMenuGroup(profileData.getMenuGroup());
					lMenuVb.setRecordIndicator(0);
					lMenuVb.setMenuStatus(0);
					ArrayList<MenuVb> childMenu = commonDao.getSubMenuItemsForMenuGroup(profileData.getMenuGroup());
					ArrayList<MenuVb> resultChilds = new ArrayList<MenuVb>();
					if(childMenu != null && !childMenu.isEmpty()){
						while(childMenu.size() > 0){
							MenuVb tmpMenuVb = childMenu.get(0);
							childMenu.remove(tmpMenuVb);
							if("N".equalsIgnoreCase(tmpMenuVb.getSeparator()))
								tmpMenuVb.setChildren(getAllChilds(tmpMenuVb,childMenu));
							resultChilds.add(tmpMenuVb);
						}
					}
					lMenuVb.setChildren(resultChilds);
					resultMenu.add(lMenuVb);
				}
			}
			result.add(profileDataList);
			result.add(resultMenu);
		}
		catch(Exception e){
			logger.error("Exception in getting menu for the user["+lCurrentUser.getVisionId()+"]. : " +  e.getMessage(),e);
			throw new RuntimeCustomException("Failed to retrieve menu for your profile. Please contact System Admin.");
		}
		return result;
	}
	public boolean isFileExists(String currentScreenName){
		try{
			String realPath = servletContext.getRealPath(currentScreenName+"Help.pdf");
			File lFile = new File(realPath);
			return lFile.exists();
		}catch (Exception exception) {
			return false;
		}	
	}
	private ArrayList<MenuVb> getAllChilds(MenuVb tmpMenuVb, List<MenuVb> pChildMenu) {
		ArrayList<MenuVb> childMenus  = new ArrayList<MenuVb>();
		while(pChildMenu.size() >0){
			MenuVb menuVb = pChildMenu.get(0);
			if(tmpMenuVb.getMenuSequence() == menuVb.getParentSequence() &&  tmpMenuVb.getMenuSequence() != menuVb.getMenuSequence()){
				childMenus.add(menuVb);
				pChildMenu.remove(menuVb);
				menuVb.setChildren(getAllChilds(menuVb,pChildMenu));
			}else{
				break;
			}
		}
		return childMenus;
	}
	public void updateUnsuccessfulLoginAttempts(String userId) {
		try{
			visionUsersDao.updateUnsuccessfulLoginAttempts(userId);
		}catch(Exception e){
			logger.error("Exception in AuthenticationBean : " +  e.getMessage(),e);
		}
	}
	
	public String getUnsuccessfulLoginAttempts(String userId) {
		try{
			String legalVehicle =visionUsersDao.getUnsuccessfulLoginAttempts(userId);
			return legalVehicle;
		}catch(Exception e){
			logger.error("Exception in getting the Login attempts : " +  e.getMessage(),e);
			return null;
		}
	}
	public VisionUsersVb getUserDetails(){
		return SessionContextHolder.getContext();
	}
	public VisionUsersDao getVisionUsersDao() {
		return visionUsersDao;
	}
	public void setVisionUsersDao(VisionUsersDao visionUsersDao) {
		this.visionUsersDao = visionUsersDao;
	}
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	public void setServletContext(ServletContext arg0) {
		servletContext = arg0;
	}
	public String getMaxLoginAttempts() {
		try{
			String MaxLogin =  getCommonDao().findVisionVariableValue("MAX_LOGIN");
			if(!ValidationUtil.isValid(MaxLogin))
				MaxLogin = "3";
			return MaxLogin;
		}catch(Exception e){
			logger.error("Exception in getting the Max Login attempts : " +  e.getMessage(),e);
			return null;
		}
	}
	public String getUserStatus(String userId) {
		try{
			if(!ValidationUtil.isValid(userId)){
				return "0";
			}
			String userStatus =visionUsersDao.getNonActiveUsers(userId);
			return userStatus;
		}catch(Exception e){
			logger.error("Exception in getting the User Status : " +  e.getMessage(),e);
			return null;
		}
	}
	public void writeUserLoginAudit(HttpServletRequest request,String userLoginId,String status,String comments,int visionId) throws UnknownHostException{
		try {
			VisionUsersVb vObject = new VisionUsersVb();
			vObject.setUserLoginId(userLoginId);
			String ipAddress = request.getRemoteAddr();
			if("0:0:0:0:0:0:0:1".equalsIgnoreCase(ipAddress)){
				ipAddress = InetAddress.getLocalHost().getHostAddress() ;
			}
			//logger.info("IP Address:"+ipAddress);
			//logger.info("Temp Host :"+request.getRemoteHost());
			InetAddress inetAddress = InetAddress.getByName(ipAddress);
			vObject.setIpAddress(ipAddress);
			vObject.setRemoteHostName(inetAddress.getHostName());
			//logger.info("Host Name:"+inetAddress.getHostName());
			vObject.setLoginStatus(status);
			vObject.setComments(comments);
			vObject.setVisionId(visionId);
			String str = ""; 
			String macAddress = ""; 
			vObject.setMacAddress(visionUsersDao.getMacAddress(ipAddress));
			//logger.info("MAC Address :"+vObject.getMacAddress());
			visionUsersDao.insertUserLoginAudit(vObject);
		}catch(Exception e){
			e.printStackTrace();
		}
	}	

	public void writeUserSSOLoginAudit(HttpServletRequest request, String accessToken, String refreshToken,
			String userLoginId, int visionId, String comments, String country, String lebook, String rpath) throws UnknownHostException{
		try {
			VisionUsersVb vObject = new VisionUsersVb();
			String ipAddress = request.getRemoteAddr();
			if("0:0:0:0:0:0:0:1".equalsIgnoreCase(ipAddress)){
				ipAddress = InetAddress.getLocalHost().getHostAddress() ;
			}
			InetAddress inetAddress = InetAddress.getByName(ipAddress);
			vObject.setIpAddress(ipAddress);
			vObject.setRemoteHostName(inetAddress.getHostName());
			vObject.setComments(comments);
			vObject.setCountry(country);
			vObject.setLeBook(lebook);
			vObject.setVisionId(visionId);
			String str = ""; 
			String macAddress = ""; 
			vObject.setMacAddress(visionUsersDao.getMacAddress(ipAddress));
			visionUsersDao.insertUserSSOLoginAudit(vObject,accessToken, refreshToken,rpath);
		}catch(Exception e){
			e.printStackTrace();
		}
	}	
	public String getOAUTHCLIENTDETAILS() {
		try{
			String userStatus =visionUsersDao.getOAUTHCLIENTDETAILS();
			return userStatus;
		}catch(Exception e){
			logger.error("Exception in getting the OAUTH_CLIENT_DETAILS : " +  e.getMessage(),e);
			return null;
		}
	}
}
