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
import com.vision.vb.FinAdjRemapsVb;
import com.vision.vb.MagnifierResultVb;
import com.vision.vb.PlanningLinesVb;
import com.vision.vb.PlanningOucVb;
import com.vision.vb.PlanningTabsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.vb.VisionPlanningConfigurationVb;
import com.vision.wb.MagnifierWb;
import com.vision.wb.VisionPlanningConfigurationWb;

public class VisionPlanningConfigurationController extends MultiActionController {
	
	private VisionPlanningConfigurationWb visionPlanningConfigurationWb;
	List<PlanningTabsVb> visionPlanningConfigurationList = new ArrayList<PlanningTabsVb>();
	List<PlanningOucVb> visionPlanningConfigurationOUCList = new ArrayList<PlanningOucVb>();
	
	
	public VisionPlanningConfigurationWb getVisionPlanningConfigurationWb() {
		return visionPlanningConfigurationWb;
	}
	public void setVisionPlanningConfigurationWb(
			VisionPlanningConfigurationWb visionPlanningConfigurationWb) {
		this.visionPlanningConfigurationWb = visionPlanningConfigurationWb;
	}
	MagnifierWb magnifierWb;
	public MagnifierWb getMagnifierWb() {
		return magnifierWb;
	}
	public void setMagnifierWb(MagnifierWb magnifierWb) {
		this.magnifierWb = magnifierWb;
	} 
	
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			ArrayList arrayList = getVisionPlanningConfigurationWb().getPageLoadValues();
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
		try{
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			
			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);
			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
			
			exceptionCode = getVisionPlanningConfigurationWb().insertRecord(visionPlanningConfigurationVb);
			exceptionCode.setActionType("Add");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	
	public ModelAndView modify(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			
			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);

			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
		
			exceptionCode = getVisionPlanningConfigurationWb().modifyRecord(visionPlanningConfigurationVb);
			exceptionCode.setActionType("Modify");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView delete(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);
			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
			exceptionCode = getVisionPlanningConfigurationWb().deleteRecord(visionPlanningConfigurationVb);
			exceptionCode.setActionType("Delete");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}	
	public ModelAndView bulkReject(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		try{
			
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);
			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
			ExceptionCode exceptionCode = getVisionPlanningConfigurationWb().reject(visionPlanningConfigurationVb);
			exceptionCode.setActionType("Reject");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView bulkApprove(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);
			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
			ExceptionCode exceptionCode = getVisionPlanningConfigurationWb().approve(visionPlanningConfigurationVb);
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
			modelAndView = new ModelAndView("VisionPlanningConfigurationPop1");
			
			ArrayList arrayList = getVisionPlanningConfigurationWb().getPageLoadValues();
			session.setAttribute("pageLoadValues", arrayList);
			
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			PlanningTabsVb planningTabsVb = new PlanningTabsVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			ServletRequestDataBinder binder1 = createBinder(request, planningTabsVb);
			binder1.bind(request);
			if(request.getParameter("vpRecordIndicator")!=null)
				planningTabsVb.setRecordIndicator(Integer.parseInt(request.getParameter("vpRecordIndicator")));
			
			ArrayList<PlanningTabsVb> list = new ArrayList<PlanningTabsVb>();
			list.add(planningTabsVb);
			visionPlanningConfigurationVb.setPlanningTabsList(list);
			List<VisionPlanningConfigurationVb> queryList = getVisionPlanningConfigurationWb().getQueryPopupResults(visionPlanningConfigurationVb);
			arrListLocal.add(queryList);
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
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				visionPlanningConfigurationVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					visionPlanningConfigurationVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				visionPlanningConfigurationVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));
			
			PlanningTabsVb planningTabsVb=new PlanningTabsVb();
			ServletRequestDataBinder binder1 = createBinder(request, planningTabsVb);
			binder1.bind(request);
			ArrayList<PlanningTabsVb> list = new ArrayList<PlanningTabsVb>();
			
			if(request.getParameter("vpRecordIndicator")!=null)
				planningTabsVb.setRecordIndicator(Integer.parseInt(request.getParameter("vpRecordIndicator")));
			
			list.add(planningTabsVb);			
			visionPlanningConfigurationVb.setPlanningTabsList(list);
			ExceptionCode exceptionCode = getVisionPlanningConfigurationWb().getQueryResults(visionPlanningConfigurationVb);
			request.getSession().setAttribute("ChildObject", planningTabsVb);
			HttpSession session = request.getSession();
			session.setAttribute("queryCollection", exceptionCode.getOtherInfo());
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
	public ModelAndView clear(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb =new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView review(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("VisionPlanningConfigurationReviewPop");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionPlanningConfigurationWb().reviewRecord(visionPlanningConfigurationVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("PlanningConfigurationReviewViewPop");
			PlanningTabsVb planningTabsVb=new PlanningTabsVb();
			ServletRequestDataBinder binder = createBinder(request, planningTabsVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getVisionPlanningConfigurationWb().reviewRecordPlanTabs(planningTabsVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView validate(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfiguration");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			PlanningTabsVb planningTabsVb=new PlanningTabsVb();
			
			
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);

			visionPlanningConfigurationOUCList = genrateTreeLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningOucList(visionPlanningConfigurationOUCList);
			
			visionPlanningConfigurationList = genrateLiist(request, visionPlanningConfigurationVb);
			visionPlanningConfigurationVb.setPlanningTabsList(visionPlanningConfigurationList);
		
			visionPlanningConfigurationVb = (VisionPlanningConfigurationVb)session.getAttribute("queryCollection");
			
			ExceptionCode exceptionCode = getVisionPlanningConfigurationWb().validate(visionPlanningConfigurationVb);
			exceptionCode.setActionType("Validate");
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public List<PlanningOucVb> genrateTreeLiist(HttpServletRequest request, VisionPlanningConfigurationVb vObjMain){
		List<PlanningOucVb> list = new ArrayList<PlanningOucVb>();
		PlanningOucVb vObject;
			vObject = new PlanningOucVb();
			if(request.getParameter("dataSource") != null)
				vObject.setDataSource(request.getParameter("dataSource"));
			vObject.setDataSource(vObjMain.getDataSource());
			
			//TREE DATA
			   String stringOucs = "";
			   ArrayList<PlanningOucVb> planningOucVb = new ArrayList<PlanningOucVb>();
			   System.out.println(request.getParameter("echoSelection2"));
			   if(request.getParameter("echoSelection2") != null && request.getParameter("echoSelection2")!= "" ){
				    if(!"".equalsIgnoreCase(request.getParameter("echoSelection2"))){
				     stringOucs = request.getParameter("echoSelection2");
				    }
			   String[] oucArray = new String[500];
			   oucArray = stringOucs.split(",");
			   for(int ctr = 0;ctr < oucArray.length;ctr++){
				    PlanningOucVb PlanningOucVbVal=new PlanningOucVb();
				    String ouc = oucArray[ctr];
				    PlanningOucVbVal.setVisionOuc( ouc.trim());
	    
				    PlanningOucVbVal.setChecked(true);
				    if(request.getParameter("year") != null)
				     PlanningOucVbVal.setYear(request.getParameter("year"));
				    if(request.getParameter("dataSource") != null)
				     PlanningOucVbVal.setDataSource(request.getParameter("dataSource"));
				    PlanningOucVbVal.setMaker(vObject.getMaker());
				    PlanningOucVbVal.setVerifier(vObject.getVerifier());
				    PlanningOucVbVal.setNewRecord(true);
				    list.add(PlanningOucVbVal);
				    
			   }
			   }
			   //End Tree Data
		return list;
	}
	
	public List<PlanningTabsVb> genrateLiist(HttpServletRequest request, VisionPlanningConfigurationVb vObjMain){
		List<PlanningTabsVb> list = new ArrayList<PlanningTabsVb>();
		PlanningTabsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new PlanningTabsVb();

			vObject.setDataSource(vObjMain.getDataSource());
			if(request.getParameter("dataSource") != null)
				vObject.setDataSource(request.getParameter("dataSource"));
			
			if(request.getParameter("year") != null)
				vObject.setYear(request.getParameter("year"));
			
			if(request.getParameter("tabSequence"+i) != null && request.getParameter("tabSequence"+i) != ""){
				vObject.setTabSequence(request.getParameter("tabSequence"+i));
		
			if(request.getParameter("chk"+i)!=null){
				if("on".equalsIgnoreCase(request.getParameter("chk"+i))){
					vObject.setChecked(true);
			
				}
			}
				if(request.getParameter("lstRecordIndicator"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
						vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));
	
				if(request.getParameter("txtStatus"+i) != null)
					if(!"-1".equalsIgnoreCase(request.getParameter("txtStatus"+i)))
						vObject.setPtStatus(Integer.parseInt(request.getParameter("txtStatus"+i)));
	
				
				if(request.getParameter("txtCaption"+i) != null)
					vObject.setCaption(request.getParameter("txtCaption"+i));
				
				if(request.getParameter("txtTemplate"+i) != null)
					vObject.setTemplate(Integer.parseInt(request.getParameter("txtTemplate"+i)));
	
				if(request.getParameter("txtBalTypes"+i) != null)
					vObject.setPlanningBalType(request.getParameter("txtBalTypes"+i));
					
					if(request.getParameter("htxtDateCreated"+i) != null)
					vObject.setDateCreation(request.getParameter("htxtDateCreated"+i));
		
				if(request.getParameter("txtOUCType"+i) != null)
					vObject.setOucType(request.getParameter("txtOUCType"+i));
	
				if(request.getParameter("htxtnewflag"+i) !=null ){
					if("true".equalsIgnoreCase(request.getParameter("htxtnewflag"+i)))
						vObject.setNewRecord(true);
				}
				if(request.getParameter("htxtMaker"+i) != null)
					if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
						vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
				
				if(request.getParameter("htxtVerifier"+i) != null)
					if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
						vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
				
				String allBaltyes = "";
				if(request.getParameter("htxtSelectedBalTypes"+i) != null){
					if(!"".equalsIgnoreCase(request.getParameter("htxtSelectedBalTypes"+i))){
						allBaltyes = request.getParameter("htxtSelectedBalTypes"+i);
						vObject.setBalTypeSelected(true);
					}
				}
				String[] balTypesValDetails = new String[100];
				balTypesValDetails = allBaltyes.split(",");
				String otherBalTyps = "";
			
				 	vObject.setInterestRateFlag("N");
				    vObject.setSpreadFlag("N");
				    vObject.setPoolRateFlag("N");
				    
				for(int ctr = 0;ctr < balTypesValDetails.length;ctr++){
					String balType = balTypesValDetails[ctr];
					if("NA-I".equalsIgnoreCase(balType)){
						vObject.setInterestRateFlag("Y");
					}else if("NA-P".equalsIgnoreCase(balType)){
						vObject.setPoolRateFlag("Y");
					}else if("NA-S".equalsIgnoreCase(balType)){
						vObject.setSpreadFlag("Y");
					}else{
						otherBalTyps=otherBalTyps+balType+",";
					}
				}
				vObject.setPlanningBalType(otherBalTyps.substring(0, otherBalTyps.length()-1));
				
				if(request.getParameter("htxtSelectedOucTypes"+i) != null){
					if(!"".equalsIgnoreCase(request.getParameter("htxtSelectedOucTypes"+i))){
						vObject.setOucType(request.getParameter("htxtSelectedOucTypes"+i));
						vObject.setOucTypeSelected(true);
					}
				}
				String stringMrlLins = "";
				if(request.getParameter("htxtSelectedMrlLines"+i) != null){
					if(!"".equalsIgnoreCase(request.getParameter("htxtSelectedMrlLines"+i))){
						stringMrlLins = request.getParameter("htxtSelectedMrlLines"+i);
						vObject.setMrlLineSelected(true);
					}
				}
				
				ArrayList<PlanningLinesVb> planningLinesList = new ArrayList<PlanningLinesVb>();
				String[] mrlLinsArray = new String[500];
				mrlLinsArray = stringMrlLins.split(",");
				for(int ctr = 0;ctr < mrlLinsArray.length;ctr++){
					PlanningLinesVb planningLinesVb = new PlanningLinesVb();
					String mrlLine = mrlLinsArray[ctr];
					planningLinesVb.setMrlAttribute(mrlLine);
					if(request.getParameter("txtMRLLinesLevel"+i) != null){
						planningLinesVb.setMrlAttributeLevel(request.getParameter("txtMRLLinesLevel"+i));
					}
					planningLinesVb.setChecked(true);
					if(request.getParameter("year") != null)
						planningLinesVb.setYear(request.getParameter("year"));
					if(request.getParameter("dataSource") != null)
						planningLinesVb.setDataSource(request.getParameter("dataSource"));
					if(request.getParameter("tabSequence"+i) != null)
						planningLinesVb.setTabSequence(request.getParameter("tabSequence"+i));
					planningLinesVb.setMaker(vObject.getMaker());
					planningLinesVb.setVerifier(vObject.getVerifier());
					planningLinesList.add(planningLinesVb);
					
				}			
				
				ArrayList<PlanningLinesVb> sessionLis = new ArrayList<PlanningLinesVb>();// sessionList Backed 
				ArrayList<PlanningLinesVb> finalLis = new ArrayList<PlanningLinesVb>();
				for(PlanningLinesVb sesPlanLinVb: sessionLis){
					for(PlanningLinesVb fontPlanLinVb: planningLinesList){
						if(fontPlanLinVb.getMrlAttribute().equalsIgnoreCase(sesPlanLinVb.getMrlAttribute())){
							finalLis.add(sesPlanLinVb);
						}else{
							fontPlanLinVb.setNewRecord(true);
							finalLis.add(fontPlanLinVb);
						}
					}
					
				}
				vObject.setMrlLinesAC(planningLinesList);
					
			list.add(vObject);
			}
		}
		return list;
	}
	
	
	public ModelAndView queryBalType(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			ArrayList arrayList = getVisionPlanningConfigurationWb().getPageLoadValues();
			modelAndView = new ModelAndView("VisionPlanningConfigurationBalTypePop1");
			PlanningTabsVb planningTabsVb = new PlanningTabsVb();
			ServletRequestDataBinder binder = createBinder(request, planningTabsVb);
			binder.bind(request);
			modelAndView.addObject("PlanningTabRequest", planningTabsVb);
			String pageData = request.getParameter("pageData");
			arrayList.add(pageData);
			session.setAttribute("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}

	public ModelAndView queryOucType(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfigurationOucTypePop1");
			ArrayList arrayList = getVisionPlanningConfigurationWb().getPageLoadValues();
			
			String pageData = request.getParameter("pageData");
			arrayList.add(pageData);
			
			session.setAttribute("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView queryMrlType(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ArrayList<Object> arrListLocal = new ArrayList<Object>();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfigurationMrlTypePop1");
			ArrayList arrayList = getVisionPlanningConfigurationWb().getPageLoadValues();
			String pageData = request.getParameter("pageData");
			arrayList.add(pageData);
			session.setAttribute("pageLoadValues", arrayList);
			return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView error(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("VisionPlanningConfigurationErrors");
			VisionPlanningConfigurationVb visionPlanningConfigurationVb=new VisionPlanningConfigurationVb();
			ServletRequestDataBinder binder = createBinder(request, visionPlanningConfigurationVb);
			binder.bind(request);
			ArrayList queryList = getVisionPlanningConfigurationWb().getErrorPageLoadValues(visionPlanningConfigurationVb);
			exceptionCode.setOtherInfo(visionPlanningConfigurationVb);
			exceptionCode = (ExceptionCode)queryList.get(0);
			modelAndView.addObject("ExceptionCode", exceptionCode);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	
	public ModelAndView queryMrlLevel(HttpServletRequest request,HttpServletResponse response){
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("VisionPlanningConfigurationMrlTypePop2");
			MagnifierResultVb magnifierResultVb = new MagnifierResultVb();
			ServletRequestDataBinder binder = createBinder(request, magnifierResultVb);
			binder.bind(request);
			
			if(magnifierResultVb.getQuery().contains("LIKE ___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("LIKE ___", "LIKE '%"));
			}
			if(magnifierResultVb.getQuery().contains("LIKE") && magnifierResultVb.getQuery().contains("---!")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---!", "%'"));	
			}
			if(magnifierResultVb.getQuery().contains("___")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("___", "'"));
			}
			if(magnifierResultVb.getQuery().contains("---")){
				magnifierResultVb.setQuery(magnifierResultVb.getQuery().replaceAll("---", "'"));
			}
			magnifierResultVb.setNumberOfCols(2);
			magnifierResultVb.setQuery(magnifierResultVb.getQuery().toUpperCase());
			
			List<MagnifierResultVb> queryList = getMagnifierWb().getQueryPopupResults(magnifierResultVb);
			exceptionCode.setOtherInfo(magnifierResultVb);
			exceptionCode.setResponse(queryList);
			modelAndView.addObject("ExceptionCode", exceptionCode);
			
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
}

