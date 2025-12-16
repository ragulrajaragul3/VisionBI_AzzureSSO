package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.exception.ExceptionCode;
import com.vision.vb.ProfileData;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.ProfilePrivilegesWb;


public class ProfilePrivilegesController extends MultiActionController {
	
	private ProfilePrivilegesWb profilePrivilegesWb;
	
	public ProfilePrivilegesWb getProfilePrivilegesWb() {
		return profilePrivilegesWb;
	}
	public void setProfilePrivilegesWb(ProfilePrivilegesWb profilePrivilegesWb) {
		this.profilePrivilegesWb = profilePrivilegesWb;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			session.removeAttribute("vObjQueryCriteria");
			modelAndView = new ModelAndView("ProfilePrivileges");
			ArrayList arrayList = getProfilePrivilegesWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			if(request.getParameter("selectedMenuGroup") != null)
				session.setAttribute("selectedMenuGroup", request.getParameter("selectedMenuGroup"));
			
			if(request.getParameter("selectedChildMenu") != null)
				session.setAttribute("selectedChildMenu", request.getParameter("selectedChildMenu"));
			
			if(request.getParameter("selectedScreenName") != null)
				session.setAttribute("selectedScreenName", request.getParameter("selectedScreenName"));
			request.getSession().removeAttribute("QueryPopupResult");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<ProfileData> profileDataList = new ArrayList<ProfileData>();
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			profileDataList = genrateLiist(request, profileData);
			exceptionCode.setOtherInfo(profileData);
			ExceptionCode exceptionCode1 = getProfilePrivilegesWb().insertRecord(exceptionCode, profileDataList);
			exceptionCode1.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<ProfileData> profileDataList = new ArrayList<ProfileData>();
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			profileDataList = genrateLiist(request, profileData);
			exceptionCode.setOtherInfo(profileData);
			ExceptionCode exceptionCode1 = getProfilePrivilegesWb().modifyRecord(exceptionCode, profileDataList);
			exceptionCode1.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ProfileData> profileDataList = new ArrayList<ProfileData>();
		try{
			
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			profileDataList = genrateLiist(request, profileData);
			ExceptionCode exceptionCode = getProfilePrivilegesWb().bulkReject(profileDataList, profileData);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<ProfileData> profileDataList = new ArrayList<ProfileData>();
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			profileDataList = genrateLiist(request, profileData);
			ExceptionCode exceptionCode = getProfilePrivilegesWb().bulkApprove(profileDataList, profileData);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("ProfilePrivilegesPop1");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			session.setAttribute("vObjQueryCriteria",profileData);
			List<ProfileData> queryList = getProfilePrivilegesWb().getQueryPopupResults(profileData);
			arrListLocal.add(getProfilePrivilegesWb().getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(1));
			arrListLocal.add(getProfilePrivilegesWb().getAlphaSubTabDao().findAlphaSubTabsByAlphaTab(2));
			arrListLocal.add(queryList);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);			
			modelAndView.addObject("queryPopupList", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			if(request.getSession().getAttribute("vObjQueryCriteria") != null){
				ProfileData tempVb = (ProfileData) request.getSession().getAttribute("vObjQueryCriteria");
				profileData.setMenuGroup(tempVb.getMenuGroup());
				profileData.setProfileStatus(tempVb.getProfileStatus());
				profileData.setRecordIndicator(tempVb.getRecordIndicator());
				profileData.setTotalRows(0);
				
			}
			ExceptionCode exceptionCode = getProfilePrivilegesWb().getQueryResults(profileData);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
			request.setAttribute("profileData", profileData);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getProfilePrivilegesWb().reviewRecord(profileData);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		List<ProfileData> profileDataList = new ArrayList<ProfileData>();
		try{
			modelAndView = new ModelAndView("ProfilePrivileges");
			ProfileData menuVb=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, menuVb);
			binder.bind(request);
			profileDataList = genrateLiist(request, menuVb);
			exceptionCode.setOtherInfo(menuVb);
			ExceptionCode exceptionCode1 = getProfilePrivilegesWb().deleteRecord(exceptionCode, profileDataList);
			exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public List<ProfileData> genrateLiist(HttpServletRequest request, ProfileData vObjMain){
		List<ProfileData> list = new ArrayList<ProfileData>();
		ProfileData vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new ProfileData();
			vObject.setUserGroup(vObjMain.getUserGroup());
			vObject.setUserProfile(vObjMain.getUserProfile());
			if(request.getParameter("lstMenuGroup"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstMenuGroup"+i)))
					vObject.setMenuGroup(Integer.parseInt(request.getParameter("lstMenuGroup"+i)));
			
			if(request.getParameter("lstProfileStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstProfileStatus"+i)))
					vObject.setProfileStatus(Integer.parseInt(request.getParameter("lstProfileStatus"+i)));
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			if(request.getParameter("txtPAdd"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPAdd"+i))){
					vObject.setProfileAdd("Y");
				}
			}
			if(request.getParameter("txtPModify"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPModify"+i))){
					vObject.setProfileModify("Y");
				}
			}
			if(request.getParameter("txtPDelete"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPDelete"+i))){
					vObject.setProfileDelete("Y");
				}
			}
			if(request.getParameter("txtPInquiry"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPInquiry"+i))){
					vObject.setProfileInquiry("Y");
				}
			}
			if(request.getParameter("txtPVerification"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPVerification"+i))){
					vObject.setProfileVerification("Y");
				}
			}
			if(request.getParameter("txtPExcelUpload"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("txtPExcelUpload"+i))){
					vObject.setProfileUpload("Y");
				}
			}
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
					vObject.setNewRecord(true);
			}
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));			
			
			if(request.getParameter("htxtMenuIcon"+i) != null)
				vObject.setMenuIcon(request.getParameter("htxtMenuIcon"+i));
			
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView menuIcon(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("TopMenuIcons");
			ProfileData profileData=new ProfileData();
			ServletRequestDataBinder binder = createBinder(request, profileData);
			binder.bind(request);
			ExceptionCode exceptionCodeTmp = new ExceptionCode();
			int i = 0;
			if(request.getParameter("rowNo") !=null ){
				i = Integer.parseInt(request.getParameter("rowNo"));
			}
			if(request.getParameter("htxtMenuIcon"+i) != null)
				profileData.setMenuIcon(request.getParameter("htxtMenuIcon"+i));
			exceptionCodeTmp.setErrorCode(i);
			exceptionCodeTmp.setOtherInfo(profileData);
			modelAndView.addObject("ExceptionCode", exceptionCodeTmp);			
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}
