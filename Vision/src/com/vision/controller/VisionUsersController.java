package com.vision.controller;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.context.ApplicationContext;
import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.vision.dao.CommonDao;
import com.vision.exception.ExceptionCode;
import com.vision.exception.RuntimeCustomException;
import com.vision.util.Constants;
import com.vision.util.ValidationUtil;
import com.vision.vb.MenuVb;
import com.vision.vb.ProfileData;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionUsersVb;
import com.vision.wb.VisionUsersStaffWb;
import com.vision.wb.VisionUsersWb;

public class VisionUsersController extends MultiActionController{
	VisionUsersWb visionUsersWb;
	private CommonDao commonDao;
	public CommonDao getCommonDao() {
		return commonDao;
	}
	public void setCommonDao(CommonDao commonDao) {
		this.commonDao = commonDao;
	}
	public VisionUsersWb getVisionUsersWb() {
		return visionUsersWb;
	}
	public void setVisionUsersWb(VisionUsersWb visionUsersWb) {
		this.visionUsersWb = visionUsersWb;
	}
	public ApplicationContext applicationContext;
	
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			if(visionUsersVb.getFile()!=null){
				visionUsersVb.setFileNmae(visionUsersVb.getFile().getOriginalFilename());
			}		
			int maxVisionId = 1;
			maxVisionId = getCommonDao().getMaxOfId();
			if(visionUsersVb.getVisionId() ==0){
				if(ValidationUtil.isValid(maxVisionId)){
					visionUsersVb.setVisionId(maxVisionId + 1);
				}
			}
			ExceptionCode exceptionCode = getVisionUsersWb().insertRecord(visionUsersVb);
			if(exceptionCode.getErrorCode() == 1){
				VisionUsersVb visionUsersTampVb = new VisionUsersVb();
				visionUsersTampVb.setVisionId(visionUsersVb.getVisionId());
				getVisionUsersWb().getQueryResults(visionUsersTampVb);
			}
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			if((visionUsersVb.getFile() != null || visionUsersVb.getFileNmae()!=null) && visionUsersVb.isProilePictureChange()){
				if(ValidationUtil.isValid(visionUsersVb.getFile().getOriginalFilename()))
					visionUsersVb.setFileNmae(visionUsersVb.getFile().getOriginalFilename());
			}
			ExceptionCode exceptionCode = getVisionUsersWb().modifyRecord(visionUsersVb);
			if(exceptionCode.getErrorCode() == 1){
				VisionUsersVb visionUsersTampVb = new VisionUsersVb();
				visionUsersTampVb.setVisionId(visionUsersVb.getVisionId());
				ExceptionCode exceptionCodeTmp =getVisionUsersWb().getQueryResults(visionUsersTampVb);
				exceptionCode.setOtherInfo(exceptionCodeTmp.getOtherInfo());
			}
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().deleteRecord(visionUsersVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().reject(visionUsersVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView approve(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().approve(visionUsersVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionUsersPop1");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			List<VisionUsersVb> queryList = getVisionUsersWb().getQueryPopupResults(visionUsersVb);
			int lenght = queryList.size();
			session.setAttribute("QueryPopupResult", ""+lenght);			
			modelAndView.addObject("queryPopupList", queryList);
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
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().getQueryResults(visionUsersVb);
			
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));			
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionUsersWb().reviewRecord(visionUsersVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionUsersVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionUsersPop1");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().bulkReject(genrateLiist(request), visionUsersVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<VisionUsersVb> list = null;
		try{
			modelAndView = new ModelAndView("VisionUsersPop1");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getVisionUsersWb().bulkApprove(genrateLiist(request), visionUsersVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);			
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public List<VisionUsersVb> genrateLiist(HttpServletRequest request){
		List<VisionUsersVb> list = new ArrayList<VisionUsersVb>();
		VisionUsersVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new VisionUsersVb();
			if(request.getParameter("txtVisionId"+i) != null)
				vObject.setVisionId(Integer.parseInt(request.getParameter("txtVisionId"+i)));
			if(request.getParameter("htxtRecordIndicator"+i) != null)
				vObject.setRecordIndicator(Integer.parseInt(request.getParameter("htxtRecordIndicator"+i)));
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			list.add(vObject);
		}
		return list;
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionUsers");
			ArrayList arrayList = getVisionUsersWb().getPageLoadValues();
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersVb=new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView unlockUser(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VisionUsers");
			VisionUsersVb visionUsersNewVb = new VisionUsersVb();
			ServletRequestDataBinder binder = createBinder(request, visionUsersNewVb);
			binder.bind(request);
			exceptionCode = getVisionUsersWb().unlockUser(visionUsersNewVb);
			exceptionCode.setOtherInfo(visionUsersNewVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("unlockUser", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			e.printStackTrace();
			return modelAndView;
		}
	}
}