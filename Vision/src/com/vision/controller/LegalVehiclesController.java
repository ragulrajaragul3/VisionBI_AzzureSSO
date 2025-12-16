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
import com.vision.vb.LegalVehiclesVb;
import com.vision.vb.LvOffsetsVb;
import com.vision.vb.ReviewResultVb;
import com.vision.wb.LegalVehiclesWb;

public class LegalVehiclesController extends MultiActionController{
	private LegalVehiclesWb legalVehiclesWb;
	List<LvOffsetsVb> lvOffSetList = new ArrayList<LvOffsetsVb>();
	
	public ModelAndView add(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		ExceptionCode exceptionCode = new ExceptionCode();
		try{
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			lvOffSetList = genrateLiist(request, legalVehiclesVb);
			legalVehiclesVb.setLvOffsets(lvOffSetList);
			exceptionCode = getLegalVehiclesWb().insertRecord(legalVehiclesVb);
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
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			lvOffSetList = genrateLiist(request, legalVehiclesVb);
			legalVehiclesVb.setLvOffsets(lvOffSetList);
			exceptionCode = getLegalVehiclesWb().modifyRecord(legalVehiclesVb);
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
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			lvOffSetList = genrateLiist(request, legalVehiclesVb);
			legalVehiclesVb.setLvOffsets(lvOffSetList);
			exceptionCode = getLegalVehiclesWb().deleteRecord(legalVehiclesVb);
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
			
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			lvOffSetList = genrateLiist(request, legalVehiclesVb);
			legalVehiclesVb.setLvOffsets(lvOffSetList);
			ExceptionCode exceptionCode = getLegalVehiclesWb().reject(legalVehiclesVb);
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
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			lvOffSetList = genrateLiist(request, legalVehiclesVb);
			legalVehiclesVb.setLvOffsets(lvOffSetList);
			ExceptionCode exceptionCode = getLegalVehiclesWb().approve(legalVehiclesVb);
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
			modelAndView = new ModelAndView("LegalVehiclesPop1");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			List<LegalVehiclesVb> queryList = getLegalVehiclesWb().getQueryPopupResults(legalVehiclesVb);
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
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			if(request.getParameter("MainPageInternalStatus")!=null)
				legalVehiclesVb.setInternalStatus(Integer.parseInt(request.getParameter("MainPageInternalStatus")));
			if(request.getParameter("MainPageCurrentPage") != null){
				if(Integer.parseInt(request.getParameter("MainPageCurrentPage"))!=0)
					legalVehiclesVb.setCurrentPage(Integer.parseInt(request.getParameter("MainPageCurrentPage")));
			}
			if(request.getParameter("MainPageTotalRows") != null)
				legalVehiclesVb.setTotalRows(Long.parseLong(request.getParameter("MainPageTotalRows")));			
			ExceptionCode exceptionCode = getLegalVehiclesWb().getQueryResults(legalVehiclesVb);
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
		String query ="QueryResults";
		try{
			modelAndView = new ModelAndView("LegalVehicles");
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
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
			LegalVehiclesVb legalVehiclesVb=new LegalVehiclesVb();
			ServletRequestDataBinder binder = createBinder(request, legalVehiclesVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLegalVehiclesWb().reviewRecord(legalVehiclesVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView reviewChild(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			modelAndView = new ModelAndView("ReviewPop");
			LvOffsetsVb offsetVb=new LvOffsetsVb();
			ServletRequestDataBinder binder = createBinder(request, offsetVb);
			binder.bind(request);
			List<ReviewResultVb> reviewList = getLegalVehiclesWb().reviewRecordChild(offsetVb);
			modelAndView.addObject("arryReviewList", reviewList);
		  return modelAndView;
		}catch (Exception e) {
			return modelAndView;
		}
	}
	public ModelAndView redirect(HttpServletRequest request,HttpServletResponse response)  {
		ModelAndView modelAndView = null;
		try{
			HttpSession session = request.getSession();
			modelAndView = new ModelAndView("LegalVehicles");
			ArrayList arrayList = getLegalVehiclesWb().getPageLoadValues();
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
	public List<LvOffsetsVb> genrateLiist(HttpServletRequest request, LegalVehiclesVb vObjMain){
		List<LvOffsetsVb> list = new ArrayList<LvOffsetsVb>();
		LvOffsetsVb vObject;
		int recordCount = Integer.parseInt(request.getParameter("htxtoffset"));
		for(int i = 0; i<recordCount; i++){
			vObject = new LvOffsetsVb();
			vObject.setLegalVehicle(vObjMain.getLegalVehicle());
			if(request.getParameter("lstRecordIndicator"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordIndicator"+i)))
					vObject.setRecordIndicator(Integer.parseInt(request.getParameter("lstRecordIndicator"+i)));

			if(request.getParameter("lstLvOffsetStatus"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstLvOffsetStatus"+i)))
					vObject.setLvOffsetStatus(Integer.parseInt(request.getParameter("lstLvOffsetStatus"+i)));

			if(request.getParameter("lstOffsetType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstOffsetType"+i)))
					vObject.setOffsetType(Integer.parseInt(request.getParameter("lstOffsetType"+i)));
			
			if(request.getParameter("txtCountry"+i) != null)
				vObject.setCountry(request.getParameter("txtCountry"+i));
			
			if(request.getParameter("txtLeBook"+i) != null)
				vObject.setLeBook(request.getParameter("txtLeBook"+i));
			
			if(request.getParameter("txtContractId"+i) != null)
				vObject.setContractId(request.getParameter("txtContractId"+i));

			if(request.getParameter("txtCustomerId"+i) != null)
				vObject.setCustomerId(request.getParameter("txtCustomerId"+i));

			if(request.getParameter("txtBsGl"+i) != null)
				vObject.setBsGl(request.getParameter("txtBsGl"+i));

			if(request.getParameter("txtPlGl"+i) != null)
				vObject.setPlGl(request.getParameter("txtPlGl"+i));

			if(request.getParameter("txtVisionOuc"+i) != null)
				vObject.setVisionOuc(request.getParameter("txtVisionOuc"+i));

			if(request.getParameter("lstRecordType"+i) != null)
				if(!"-1".equalsIgnoreCase(request.getParameter("lstRecordType"+i)))
					vObject.setRecordType(Integer.parseInt(request.getParameter("lstRecordType"+i)));
			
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
			if(request.getParameter("htxtMaker"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtMaker"+i)))
					vObject.setMaker(Long.parseLong(request.getParameter("htxtMaker"+i)));
			
			if(request.getParameter("htxtVerifier"+i) != null)
				if(!"".equalsIgnoreCase(request.getParameter("htxtVerifier"+i)))
					vObject.setVerifier(Long.parseLong(request.getParameter("htxtVerifier"+i)));
			list.add(vObject);
		}
		return list;
	}
	public LegalVehiclesWb getLegalVehiclesWb() {
		return legalVehiclesWb;
	}
	public void setLegalVehiclesWb(LegalVehiclesWb legalVehiclesWb) {
		this.legalVehiclesWb = legalVehiclesWb;
	}

}
