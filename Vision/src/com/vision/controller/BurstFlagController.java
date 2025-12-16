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
import com.vision.vb.BurstFlagVb;
import com.vision.vb.BurstFlagVb;
import com.vision.vb.DataAcquisitionDynamicVb;
import com.vision.wb.BurstFlagWb;
import com.vision.dao.BurstFlagDao;

public class BurstFlagController extends MultiActionController{
	private BurstFlagWb burstFlagWb;
	private BurstFlagDao burstFlagDao;
	
	public BurstFlagWb getBurstFlagWb() {
		return burstFlagWb;
	}
	public void setBurstFlagWb(BurstFlagWb burstFlagWb) {
		this.burstFlagWb = burstFlagWb;
	}
	public BurstFlagDao getBurstFlagDao() {
		return burstFlagDao;
	}

	public void setBurstFlagDao(BurstFlagDao burstFlagDao) {
		this.burstFlagDao = burstFlagDao;
	}
//List<BuildControlsVb> buildControlsList = new ArrayList<BuildControlsVb>();
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BurstFlagVb> burstFlagList = new ArrayList<BurstFlagVb>();
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			burstFlagList = genrateLiist(request, burstFlagVb);
			exceptionCode.setOtherInfo(burstFlagVb);
			exceptionCode = getBurstFlagWb().modifyRecord(exceptionCode,burstFlagList);
			exceptionCode.setActionType("Modify");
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
			modelAndView = new ModelAndView("BurstFlagPop");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			List<BurstFlagVb> queryList = getBurstFlagWb().getQueryPopupResults(burstFlagVb);
			int length = queryList.size();
			session.setAttribute("QueryPopupResult", ""+length);
			modelAndView.addObject("queryPopupList", queryList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryResults(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		ArrayList arrListPrompt = new ArrayList();
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			ExceptionCode exceptionCode = getBurstFlagWb().getQueryResults(burstFlagVb);
			if(request.getSession().getAttribute("QueryPopupResult")!=null)
				request.getSession().setAttribute("QueryPopupResult", request.getSession().getAttribute("QueryPopupResult"));
			arrListPrompt =(ArrayList) getBurstFlagDao().getPromptsId(burstFlagVb);
			arrListLocal.add(query);
			arrListLocal.add(exceptionCode);
			modelAndView.addObject("QueryResults", arrListLocal);
			modelAndView.addObject("PromptIdResult", arrListPrompt);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BurstFlagVb> burstList = new ArrayList<BurstFlagVb>();
		ExceptionCode exceptionCode =new ExceptionCode();
		try{	
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb busrtVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, busrtVb);
			binder.bind(request);
			burstList = genrateLiist(request, busrtVb);
			exceptionCode.setOtherInfo(busrtVb);
			exceptionCode = getBurstFlagWb().insertRecord(exceptionCode,burstList);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	private List<BurstFlagVb> genrateLiist(HttpServletRequest request,BurstFlagVb vObjMain) {
		List<BurstFlagVb> list = new ArrayList<BurstFlagVb>();
		BurstFlagVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject =new BurstFlagVb();
			vObject.setReportId(vObjMain.getReportId());
			vObject.setBurstId(vObjMain.getBurstId());
			vObject.setBurstIdDesc(vObjMain.getBurstIdDesc());
			//vObject.setUserId(vObjMain.getUserId());
			if(request.getParameter("txtSeqNo"+i) != null)
				vObject.setSerialNo(request.getParameter("txtSeqNo"+i));
			
			if(request.getParameter("hiddtxtpromptValueOne"+i) != null)
				System.out.println(request.getParameter("hiddtxtpromptValueOne"+i));
				vObject.setPromptvalue1(request.getParameter("hiddtxtpromptValueOne"+i));	
		
			if(request.getParameter("hiddtxtpromptValueTwo"+i) != null)
				vObject.setPromptvalue2(request.getParameter("hiddtxtpromptValueTwo"+i));	
			
			if(request.getParameter("hiddtxtpromptValueThree"+i) != null)
				vObject.setPromptvalue3(request.getParameter("hiddtxtpromptValueThree"+i));
			
			if(request.getParameter("hiddtxtpromptValueFour"+i) != null)
				vObject.setPromptvalue4(request.getParameter("hiddtxtpromptValueFour"+i));
			
			if(request.getParameter("hiddtxtpromptValueFive"+i) != null)
				vObject.setPromptvalue5(request.getParameter("hiddtxtpromptValueFive"+i));
			
			if(request.getParameter("hiddtxtpromptValueSix"+i) != null)
				vObject.setPromptvalue6(request.getParameter("hiddtxtpromptValueSix"+i));
			
			if(request.getParameter("hiddtxtpromptValueOneDesc"+i) != null)
				vObject.setPromptdesc1(request.getParameter("hiddtxtpromptValueOneDesc"+i));
			
			if(request.getParameter("hiddtxtpromptValueTwoDesc"+i) != null)
				vObject.setPromptdesc2(request.getParameter("hiddtxtpromptValueTwoDesc"+i));
			
			if(request.getParameter("hiddtxtpromptValueThreeDesc"+i) != null)
				vObject.setPromptdesc3(request.getParameter("hiddtxtpromptValueThreeDesc"+i));
			
			if(request.getParameter("hiddtxtpromptValueFourDesc"+i) != null)
				vObject.setPromptdesc4(request.getParameter("hiddtxtpromptValueFourDesc"+i));
			
			if(request.getParameter("hiddtxtpromptValueFiveDesc"+i) != null)
				vObject.setPromptdesc5(request.getParameter("hiddtxtpromptValueFiveDesc"+i));
			
			if(request.getParameter("hiddtxtpromptValueSixDesc"+i) != null)
				vObject.setPromptdesc6(request.getParameter("hiddtxtpromptValueSixDesc"+i));
			
			if(request.getParameter("txthidEmailTo"+i) != null)
				vObject.setEmailto(request.getParameter("txthidEmailTo"+i));
			
			if(request.getParameter("txtEmailstatus"+i) != null)
				vObject.setEmailstatus(request.getParameter("txtEmailstatus"+i));
			
			if(request.getParameter("txthidEmailSub"+i) != null)
				vObject.setEmailsubject(request.getParameter("txthidEmailSub"+i));
			
			if(request.getParameter("txthidEmailBody"+i) != null)
				vObject.setEmailbody(request.getParameter("txthidEmailBody"+i));
		 
			if(request.getParameter("lstBurstStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstBurstStatus"+i)))
					vObject.setRsbStatus(Integer.parseInt(request.getParameter("lstBurstStatus"+i)));
			
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
			
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			
			if(request.getParameter("htxtDateCreated"+i) != null)
				vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
			
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
				}
			}
			if(request.getParameter("htxtnewflag"+i) !=null ){
				if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
	      		vObject.setNewRecord(true);
			}
			list.add(vObject);
		
		}
	return list;
}
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		/*String query ="QueryResults";*/
		try{
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("BurstFlag");
			ArrayList arrayList = getBurstFlagWb().getPageLoadValues();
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

	@SuppressWarnings("unchecked")
public ModelAndView Prompts(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("BurstPrompts");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			//BurstFlagVb burstVb=new BurstFlagVb();
			List<BurstFlagVb> burstPrompt = null;
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			burstPrompt =getBurstFlagDao().getPromptsId(burstFlagVb);
			if(burstPrompt != null){
				burstFlagVb=burstPrompt.get(0);				
			}
			ExceptionCode exceptionCode = getBurstFlagWb().getQueryForPrompts(burstFlagVb);
			modelAndView.addObject("BurstpromptsPageLoadValues", exceptionCode);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		List<BurstFlagVb> burstFlagList = new ArrayList<BurstFlagVb>();
		try{
			
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			burstFlagList = genrateLiist(request, burstFlagVb);
			ExceptionCode exceptionCode = getBurstFlagWb().bulkReject(burstFlagList, burstFlagVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BurstFlagVb> burstFlagList = new ArrayList<BurstFlagVb>();
		try{
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb=new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			burstFlagList = genrateLiist(request, burstFlagVb);
			ExceptionCode exceptionCode = getBurstFlagWb().bulkApprove(burstFlagList, burstFlagVb);
			exceptionCode.setActionType("Approve");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		List<BurstFlagVb> burstFlagList = new ArrayList<BurstFlagVb>();
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("BurstFlag");
			BurstFlagVb burstFlagVb  =new BurstFlagVb();
			ServletRequestDataBinder binder = createBinder(request, burstFlagVb);
			binder.bind(request);
			burstFlagList = genrateLiist(request, burstFlagVb);
			 exceptionCode.setOtherInfo(burstFlagVb);
			 ExceptionCode exceptionCode1 = getBurstFlagWb().deleteRecord(exceptionCode,burstFlagList);
			 exceptionCode1.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode1);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
}
