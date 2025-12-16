package com.vision.controller;

import java.util.ArrayList;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.web.bind.ServletRequestDataBinder;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.multiaction.MultiActionController;

import com.jcraft.jsch.Session;
import com.vision.exception.ExceptionCode;
import com.vision.util.ValidationUtil;
import com.vision.vb.GLCodesVb;
import com.vision.vb.OucAttributesVb;
import com.vision.vb.OucAttributeLevelsVb;
import com.vision.vb.OucCodesVb;
import com.vision.vb.OucLevelsVb;
import com.vision.vb.OucLevelVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.OucAttributeLevelsWb;
import com.vision.wb.OucCodesWb;
import com.vision.wb.OucLevelsWb;;


public class OucCodesController extends MultiActionController {
	private OucCodesWb oucCodesWb; 
	private OucAttributeLevelsWb oucAttributeLevelsWb;
	private OucLevelsWb oucLevelsWb;
	
	public OucLevelsWb getOucLevelsWb() {
		return oucLevelsWb;
	}

	public void setOucLevelsWb(OucLevelsWb oucLevelsWb) {
		this.oucLevelsWb = oucLevelsWb;
	}

	public OucCodesWb getOucCodesWb() {
		return oucCodesWb;
	}

	public void setOucCodesWb(OucCodesWb oucCodesWb) {
		this.oucCodesWb = oucCodesWb;
	}

	public OucAttributeLevelsWb getOucAttributeLevelsWb() {
		return oucAttributeLevelsWb;
	}

	public void setOucAttributeLevelsWb(OucAttributeLevelsWb oucAttributeLevelsWb) {
		this.oucAttributeLevelsWb = oucAttributeLevelsWb;
	}

	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OUCCodes");
			ArrayList arrayList = getOucCodesWb().getPageLoadValues();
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
		try{
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().insertRecord(productCodesVb);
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
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().modifyRecord(productCodesVb);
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
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().deleteRecord(productCodesVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	
	public ModelAndView queryPopup(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OucCodesPop1");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			List<OucCodesVb> queryList = getOucCodesWb().getQueryPopupResults(productCodesVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			session.setAttribute("queryListTmp", queryList);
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
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb oucCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, oucCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().getQueryResults(oucCodesVb);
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
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getOucCodesWb().reviewRecord(productCodesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView reject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb oucCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, oucCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().reject(oucCodesVb);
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
			modelAndView = new ModelAndView("OUCCodes");
			OucCodesVb oucCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, oucCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().approve(oucCodesVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView oucAttributesAddMod(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OucCodesAddModify");
			OucAttributesVb oucAttributesVb=new OucAttributesVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributesVb);
			binder.bind(request);
			List<OucAttributesVb> queryList = getOucAttributeLevelsWb().getPageLoadValues(oucAttributesVb);
			session.setAttribute("childPageLoadValues", queryList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView addModLevel(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OucCodesLevelAddModify");
			OucLevelsVb oucLevelsVb=new OucLevelsVb();
			OucLevelVb oucLevelVb = new OucLevelVb();
			OucCodesVb oucCodeVb = new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, oucLevelVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, oucCodeVb);
			binder2.bind(request);
			int currentLevel = oucCodeVb.getLevel();
			if(currentLevel == 1){
				oucLevelsVb.setOucLevel01Vb(oucLevelVb);
				if(!ValidationUtil.isValid(oucLevelVb.getOucCurrentLevel())){
					oucLevelsVb.setNewRecord(true);
				}
			}else if(currentLevel == 2){
				oucLevelsVb.setOucLevel02Vb(oucLevelVb);
				if(!ValidationUtil.isValid(oucLevelVb.getOucCurrentLevel())){
					oucLevelsVb.setNewRecord(true);
				}
			}else if(currentLevel == 3){
				oucLevelsVb.setOucLevel03Vb(oucLevelVb);
				if(!ValidationUtil.isValid(oucLevelVb.getOucCurrentLevel())){
					oucLevelsVb.setNewRecord(true);
				}
			}
			else if(currentLevel == 4){
				oucLevelsVb.setOucLevel04Vb(oucLevelVb);
				if(!ValidationUtil.isValid(oucLevelVb.getOucCurrentLevel())){
					oucLevelsVb.setNewRecord(true);
				}
			}
			ExceptionCode exceptionCode = getOucLevelsWb().getQueryResults(oucLevelsVb,currentLevel);
			exceptionCode.setRequest(oucCodeVb);
			session.setAttribute("OucCodeLinkLevel", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView oucAttrModify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<OucAttributesVb> oucAttrList = new ArrayList<OucAttributesVb>();
		try{
			modelAndView = new ModelAndView("OucCodesAddModify");
			OucAttributesVb oucAttributesVb = new OucAttributesVb();
			OucAttributeLevelsVb oucAttributeLevelsVb = new OucAttributeLevelsVb();
			ServletRequestDataBinder binder = createBinder(request, oucAttributesVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, oucAttributeLevelsVb);
			binder1.bind(request);
			oucAttributesVb.setChecked(true);
			oucAttributesVb.setOucAttrStatus(0);
			oucAttrList.add(oucAttributesVb);
			oucAttributeLevelsVb.setOucAttLevelStatus(0);
			oucAttributeLevelsVb.setRecordIndicator(oucAttributesVb.getRecordIndicator());
			oucAttributeLevelsVb.setOucAttributeLevel(oucAttributesVb.getOucAttributeLevel());
			oucAttributeLevelsVb.setOucAttributeLevelDesc(oucAttributesVb.getOucAttributeLevelDesc());
			oucAttributeLevelsVb.setOucAttributesList(oucAttrList);
			ExceptionCode exceptionCode = getOucAttributeLevelsWb().modifyRecord(oucAttributeLevelsVb);
			exceptionCode.setRequest(oucAttributesVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView oucCodeLevelsModify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("OucCodesLevelAddModify");
			OucLevelsVb oucLevelsVb = new OucLevelsVb();
			OucCodesVb oucCodesVb = new OucCodesVb();
			OucLevelVb oucLevelVb = new OucLevelVb(); 
			ServletRequestDataBinder binder = createBinder(request, oucLevelsVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, oucCodesVb);
			binder1.bind(request);
			ServletRequestDataBinder binder2 = createBinder(request, oucLevelVb);
			binder2.bind(request);
			oucLevelVb.setOucLevelStatus(0);
			oucLevelVb.setChecked(true);
			if(oucCodesVb.getLevel() == 1){
				oucLevelsVb.setOucLevel01Vb(oucLevelVb);
			}else if(oucCodesVb.getLevel() == 2){
				oucLevelsVb.setOucLevel02Vb(oucLevelVb);
			}else if(oucCodesVb.getLevel() == 3){
				oucLevelsVb.setOucLevel03Vb(oucLevelVb);
			}else if(oucCodesVb.getLevel() == 4){
				oucLevelsVb.setOucLevel04Vb(oucLevelVb);
			}
			ExceptionCode exceptionCode = getOucLevelsWb().modifyRecord(oucLevelsVb);
			exceptionCode.setActionType("Modify");
			exceptionCode.setRequest(oucLevelsVb);
			modelAndView.addObject("ExceptionCodeModLevel", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<OucCodesVb> list = null;
		try{
			modelAndView = new ModelAndView("OucCodesPop1");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().bulkReject(genrateLiist(request), productCodesVb);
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
		List<OucCodesVb> list = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("OucCodesPop1");
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getOucCodesWb().bulkApprove(genrateLiist(request), productCodesVb);
			int length = ((ArrayList)exceptionCode.getOtherInfo()).size();
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", ""+length);
			if(exceptionCode.getErrorCode() == 20){
				exceptionCode.setOtherInfo(session.getAttribute("queryListTmp"));
			}
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<OucCodesVb> genrateLiist(HttpServletRequest request){
		List<OucCodesVb> list = new ArrayList<OucCodesVb>();
		OucCodesVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("txtRecodCount"));
		for(int i = 1; i<recordCount; i++){
			vObject = new OucCodesVb();
			if(request.getParameter("txtVisionOUC"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOUC"+i));
			if(request.getParameter("txtVisionOUCDesc"+i) != null)
				vObject.setOucShortDesc(request.getParameter("txtVisionOUCDesc"+i));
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
	
	public ModelAndView loadSelectLang(HttpServletRequest request,HttpServletResponse response) {
		ModelAndView modelAndView = null;
		try{
			OucCodesVb productCodesVb=new OucCodesVb();
			ServletRequestDataBinder binder = createBinder(request, productCodesVb);
			binder.bind(request);
			modelAndView = new ModelAndView("OUCCodes");
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}		
	}
}
